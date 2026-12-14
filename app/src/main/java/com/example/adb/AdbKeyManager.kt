package com.example.adb

import android.content.Context
import android.util.Base64
import org.conscrypt.Conscrypt
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.math.BigInteger
import java.net.Socket
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.security.KeyFactory
import java.security.KeyPair
import java.security.KeyPairGenerator
import java.security.Principal
import java.security.PrivateKey
import java.security.Security
import java.security.Signature
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate
import java.security.interfaces.RSAPublicKey
import java.security.spec.PKCS8EncodedKeySpec
import java.security.spec.X509EncodedKeySpec
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.X509ExtendedKeyManager
import javax.net.ssl.X509TrustManager

class AdbKeyManager(private val context: Context) {

    data class AdbCredentials(
        val keyPair: KeyPair,
        val certificate: X509Certificate,
        val adbPublicKeyBytes: ByteArray,
        val adbPublicKeyString: String
    )

    companion object {
        private const val KEY_DIR = "adb_keys"
        private const val PRIVATE_KEY_FILE = "adb_private.pk8"
        private const val PUBLIC_KEY_FILE = "adb_public.x509"
        private const val CERT_FILE = "adb_cert.der"
        private const val ANDROID_PUBKEY_MODULUS_SIZE = 256
        private const val ANDROID_PUBKEY_MODULUS_WORDS = 64

        init {
            if (Security.getProvider("Conscrypt") == null) {
                Security.insertProviderAt(Conscrypt.newProvider(), 1)
            }
        }
    }

    private var cachedCredentials: AdbCredentials? = null

    @Synchronized
    fun getOrCreateCredentials(): AdbCredentials {
        cachedCredentials?.let { return it }

        val dir = File(context.filesDir, KEY_DIR).apply { mkdirs() }
        val privFile = File(dir, PRIVATE_KEY_FILE)
        val pubFile = File(dir, PUBLIC_KEY_FILE)
        val certFile = File(dir, CERT_FILE)

        val keyPair: KeyPair
        val certificate: X509Certificate

        if (privFile.exists() && pubFile.exists() && certFile.exists()) {
            val loaded = runCatching {
                val kf = KeyFactory.getInstance("RSA")
                val priv = kf.generatePrivate(PKCS8EncodedKeySpec(privFile.readBytes()))
                val pub = kf.generatePublic(X509EncodedKeySpec(pubFile.readBytes()))
                val cf = CertificateFactory.getInstance("X.509")
                val cert = cf.generateCertificate(ByteArrayInputStream(certFile.readBytes())) as X509Certificate
                KeyPair(pub, priv) to cert
            }.getOrNull()

            if (loaded != null) {
                keyPair = loaded.first
                certificate = loaded.second
            } else {
                val generated = generateNewKeyPairAndCert(privFile, pubFile, certFile)
                keyPair = generated.first
                certificate = generated.second
            }
        } else {
            val generated = generateNewKeyPairAndCert(privFile, pubFile, certFile)
            keyPair = generated.first
            certificate = generated.second
        }

        val rsaPub = keyPair.public as RSAPublicKey
        val adbPubBytes = encodeAdbPublicKey(rsaPub)
        val adbPubString = Base64.encodeToString(adbPubBytes, Base64.NO_WRAP) + " fcmzero@android"

        return AdbCredentials(
            keyPair = keyPair,
            certificate = certificate,
            adbPublicKeyBytes = adbPubBytes,
            adbPublicKeyString = adbPubString
        ).also { cachedCredentials = it }
    }

    private fun generateNewKeyPairAndCert(
        privFile: File,
        pubFile: File,
        certFile: File
    ): Pair<KeyPair, X509Certificate> {
        val kpg = KeyPairGenerator.getInstance("RSA")
        kpg.initialize(2048)
        val kp = kpg.generateKeyPair()
        val cert = createSelfSignedCertificate(kp)
        privFile.writeBytes(kp.private.encoded)
        pubFile.writeBytes(kp.public.encoded)
        certFile.writeBytes(cert.encoded)
        return kp to cert
    }

    fun createSslContext(): SSLContext {
        val creds = getOrCreateCredentials()
        val keyManager = object : X509ExtendedKeyManager() {
            override fun getClientAliases(keyType: String?, issuers: Array<out Principal>?): Array<String> =
                arrayOf("adbkey")

            override fun chooseClientAlias(
                keyTypes: Array<out String>?,
                issuers: Array<out Principal>?,
                socket: Socket?
            ): String = "adbkey"

            override fun getServerAliases(keyType: String?, issuers: Array<out Principal>?): Array<String>? = null

            override fun chooseServerAlias(
                keyType: String?,
                issuers: Array<out Principal>?,
                socket: Socket?
            ): String? = null

            override fun getCertificateChain(alias: String?): Array<X509Certificate> =
                arrayOf(creds.certificate)

            override fun getPrivateKey(alias: String?): PrivateKey = creds.keyPair.private
        }

        val trustAll = arrayOf<TrustManager>(object : X509TrustManager {
            override fun checkClientTrusted(chain: Array<out X509Certificate>?, authType: String?) = Unit
            override fun checkServerTrusted(chain: Array<out X509Certificate>?, authType: String?) = Unit
            override fun getAcceptedIssuers(): Array<X509Certificate> = emptyArray()
        })

        return SSLContext.getInstance("TLSv1.3", Conscrypt.newProvider()).apply {
            init(arrayOf(keyManager), trustAll, null)
        }
    }

    fun signAuthToken(token: ByteArray): ByteArray {
        val creds = getOrCreateCredentials()
        // ADB AUTH_SIGNATURE signs the 20-byte SHA-1 digest with RSA PKCS#1 v1.5 + SHA-1 DigestInfo prefix
        val sha1Prefix = byteArrayOf(
            0x30, 0x21, 0x30, 0x09, 0x06, 0x05, 0x2b, 0x0e,
            0x03, 0x02, 0x1a, 0x05, 0x00, 0x04, 0x14
        )
        val cipher = javax.crypto.Cipher.getInstance("RSA/ECB/PKCS1Padding")
        cipher.init(javax.crypto.Cipher.ENCRYPT_MODE, creds.keyPair.private)
        return cipher.doFinal(sha1Prefix + token)
    }

    private fun encodeAdbPublicKey(publicKey: RSAPublicKey): ByteArray {
        val r32 = BigInteger.ONE.shiftLeft(32)
        val n = publicKey.modulus
        val r = BigInteger.ONE.shiftLeft(ANDROID_PUBKEY_MODULUS_SIZE * 8)
        val rr = r.multiply(r).mod(n)
        val n0 = n.mod(r32)
        val n0inv = r32.subtract(n0.modInverse(r32)).mod(r32)

        val buffer = ByteBuffer.allocate(524).order(ByteOrder.LITTLE_ENDIAN)
        buffer.putInt(ANDROID_PUBKEY_MODULUS_WORDS)
        buffer.putInt(n0inv.toInt())
        buffer.put(toLittleEndianPadded(n, ANDROID_PUBKEY_MODULUS_SIZE))
        buffer.put(toLittleEndianPadded(rr, ANDROID_PUBKEY_MODULUS_SIZE))
        buffer.putInt(publicKey.publicExponent.toInt())
        return buffer.array()
    }

    private fun toLittleEndianPadded(value: BigInteger, size: Int): ByteArray {
        val bigEndian = value.toByteArray()
        val out = ByteArray(size)
        var outIndex = 0
        for (i in bigEndian.indices.reversed()) {
            if (outIndex >= size) break
            out[outIndex++] = bigEndian[i]
        }
        return out
    }

    private fun createSelfSignedCertificate(keyPair: KeyPair): X509Certificate {
        val now = System.currentTimeMillis()
        val notBefore = Date(now - 86_400_000L)
        val notAfter = Date(now + 3650L * 86_400_000L)
        val serial = BigInteger(64, java.security.SecureRandom()).abs().max(BigInteger.ONE)

        val sigAlgId = derSequence(
            derOid(byteArrayOf(0x2A, 0x86.toByte(), 0x48, 0x86.toByte(), 0xF7.toByte(), 0x0D, 0x01, 0x01, 0x0B)), // sha256WithRSAEncryption
            byteArrayOf(0x05, 0x00) // NULL
        )

        val commonName = derSequence(
            derSet(
                derSequence(
                    derOid(byteArrayOf(0x55, 0x04, 0x03)), // CN
                    derUtf8String("FCM Zero")
                )
            )
        )

        val validity = derSequence(
            derUtcTime(notBefore),
            derUtcTime(notAfter)
        )

        val version = derContextTag(0, derInteger(BigInteger.valueOf(2)))

        val tbs = derSequence(
            version,
            derInteger(serial),
            sigAlgId,
            commonName,
            validity,
            commonName,
            keyPair.public.encoded
        )

        val signature = Signature.getInstance("SHA256withRSA").apply {
            initSign(keyPair.private)
            update(tbs)
        }.sign()

        val certBytes = derSequence(
            tbs,
            sigAlgId,
            derBitString(signature)
        )

        return CertificateFactory.getInstance("X.509")
            .generateCertificate(ByteArrayInputStream(certBytes)) as X509Certificate
    }

    private fun derLength(len: Int): ByteArray {
        if (len < 128) return byteArrayOf(len.toByte())
        val bytes = mutableListOf<Byte>()
        var temp = len
        while (temp > 0) {
            bytes.add(0, (temp and 0xFF).toByte())
            temp = temp ushr 8
        }
        return byteArrayOf((0x80 or bytes.size).toByte()) + bytes.toByteArray()
    }

    private fun derTlv(tag: Int, content: ByteArray): ByteArray {
        val lenBytes = derLength(content.size)
        return ByteArrayOutputStream().apply {
            write(tag)
            write(lenBytes)
            write(content)
        }.toByteArray()
    }

    private fun derSequence(vararg items: ByteArray): ByteArray {
        val out = ByteArrayOutputStream()
        items.forEach { out.write(it) }
        return derTlv(0x30, out.toByteArray())
    }

    private fun derSet(vararg items: ByteArray): ByteArray {
        val out = ByteArrayOutputStream()
        items.forEach { out.write(it) }
        return derTlv(0x31, out.toByteArray())
    }

    private fun derContextTag(tagNum: Int, content: ByteArray): ByteArray =
        derTlv(0xA0 or tagNum, content)

    private fun derInteger(value: BigInteger): ByteArray =
        derTlv(0x02, value.toByteArray())

    private fun derOid(encodedOid: ByteArray): ByteArray =
        derTlv(0x06, encodedOid)

    private fun derUtf8String(text: String): ByteArray =
        derTlv(0x0C, text.toByteArray(Charsets.UTF_8))

    private fun derBitString(bytes: ByteArray): ByteArray =
        derTlv(0x03, byteArrayOf(0x00) + bytes)

    private fun derUtcTime(date: Date): ByteArray {
        val fmt = SimpleDateFormat("yyMMddHHmmss'Z'", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }
        return derTlv(0x17, fmt.format(date).toByteArray(Charsets.US_ASCII))
    }
}
