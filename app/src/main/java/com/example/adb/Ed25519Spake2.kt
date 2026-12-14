package com.example.adb

import java.math.BigInteger
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.security.MessageDigest
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.Mac
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

/**
 * Pure Kotlin implementation of BoringSSL's SPAKE2 over Edwards25519 (spake25519)
 * matching Android Wireless Debugging (ADB pairing_auth.cpp) + HKDF-SHA256 + AES-128-GCM.
 */
object Ed25519Spake2 {

    private val P = BigInteger.ONE.shiftLeft(255).subtract(BigInteger.valueOf(19))
    private val L = BigInteger.ONE.shiftLeft(252)
        .add(BigInteger("27742317777372353535851937790883648493"))
    private val D = BigInteger("-121665")
        .multiply(BigInteger("121666").modInverse(P))
        .mod(P)
    private val TWO_D = D.shiftLeft(1).mod(P)
    private val SQRT_M1 = BigInteger("2").modPow(P.subtract(BigInteger.ONE).shiftRight(2), P)

    private val CLIENT_NAME = "adb pair client".toByteArray(Charsets.UTF_8)
    private val SERVER_NAME = "adb pair server".toByteArray(Charsets.UTF_8)
    private val HKDF_INFO = "adb pairing_auth aes-128-gcm key".toByteArray(Charsets.UTF_8)

    // RFC 9382 / BoringSSL spake25519 M & N points
    private val M_BYTES = hexToBytes("d048032c6ea0b6d697ddc2e86bda85a33adac920f1bf18e1b0c6d166a5cecdaf")
    private val N_BYTES = hexToBytes("d3bfb518f44f3430f29d0c92af503865a1ed3281dc69b35dd868ba85f886c4ab")

    private val BASE_Y = BigInteger.valueOf(4).multiply(BigInteger.valueOf(5).modInverse(P)).mod(P)
    private val BASE_X = recoverX(BASE_Y, 0)!!

    data class ExtPoint(
        val x: BigInteger,
        val y: BigInteger,
        val z: BigInteger,
        val t: BigInteger
    ) {
        companion object {
            val IDENTITY = ExtPoint(BigInteger.ZERO, BigInteger.ONE, BigInteger.ONE, BigInteger.ZERO)
            val BASE = ExtPoint(BASE_X, BASE_Y, BigInteger.ONE, BASE_X.multiply(BASE_Y).mod(P))
        }
    }

    private val POINT_M: ExtPoint by lazy {
        decodePoint(M_BYTES) ?: error("Invalid constant M")
    }

    private val POINT_N: ExtPoint by lazy {
        decodePoint(N_BYTES) ?: error("Invalid constant N")
    }

    class Spake2ClientSession(password: ByteArray) {
        private val passwordHash: ByteArray =
            MessageDigest.getInstance("SHA-512").digest(password)
        private val passwordScalar: BigInteger =
            fromLittleEndian(passwordHash).mod(L)
        private val myPrivateScalar: BigInteger
        private val myMessage: ByteArray

        init {
            val privBytes = ByteArray(32).also { SecureRandom().nextBytes(it) }
            privBytes[0] = (privBytes[0].toInt() and 248).toByte()
            privBytes[31] = (privBytes[31].toInt() and 63).toByte()
            privBytes[31] = (privBytes[31].toInt() or 64).toByte()
            myPrivateScalar = fromLittleEndian(privBytes)

            val xB = scalarMult(ExtPoint.BASE, myPrivateScalar)
            val wM = scalarMult(POINT_M, passwordScalar)
            val alicePoint = pointAdd(xB, wM)
            myMessage = encodePoint(alicePoint)
        }

        fun getMyMessage(): ByteArray = myMessage.copyOf()

        fun processServerMessage(serverMsg: ByteArray): ByteArray? {
            if (serverMsg.size != 32) return null
            val serverPoint = decodePoint(serverMsg) ?: return null

            val wN = scalarMult(POINT_N, passwordScalar)
            val unblinded = pointAdd(serverPoint, pointNegate(wN))
            val kPoint = scalarMult(unblinded, myPrivateScalar)
            val kBytes = encodePoint(kPoint)

            val digest = MessageDigest.getInstance("SHA-256")
            fun updateBlock(data: ByteArray) {
                digest.update(le64(data.size.toLong()))
                digest.update(data)
            }
            updateBlock(CLIENT_NAME)
            updateBlock(SERVER_NAME)
            updateBlock(myMessage)
            updateBlock(serverMsg)
            updateBlock(kBytes)
            updateBlock(passwordHash)
            return digest.digest()
        }
    }

    internal class Spake2ServerSession(password: ByteArray) {
        private val passwordHash: ByteArray =
            MessageDigest.getInstance("SHA-512").digest(password)
        private val passwordScalar: BigInteger =
            fromLittleEndian(passwordHash).mod(L)
        private val myPrivateScalar: BigInteger
        private val myMessage: ByteArray

        init {
            val privBytes = ByteArray(32).also { SecureRandom().nextBytes(it) }
            privBytes[0] = (privBytes[0].toInt() and 248).toByte()
            privBytes[31] = (privBytes[31].toInt() and 63).toByte()
            privBytes[31] = (privBytes[31].toInt() or 64).toByte()
            myPrivateScalar = fromLittleEndian(privBytes)

            val yB = scalarMult(ExtPoint.BASE, myPrivateScalar)
            val wN = scalarMult(POINT_N, passwordScalar)
            val bobPoint = pointAdd(yB, wN)
            myMessage = encodePoint(bobPoint)
        }

        fun getMyMessage(): ByteArray = myMessage.copyOf()

        fun processClientMessage(clientMsg: ByteArray): ByteArray? {
            if (clientMsg.size != 32) return null
            val clientPoint = decodePoint(clientMsg) ?: return null

            val wM = scalarMult(POINT_M, passwordScalar)
            val unblinded = pointAdd(clientPoint, pointNegate(wM))
            val kPoint = scalarMult(unblinded, myPrivateScalar)
            val kBytes = encodePoint(kPoint)

            val digest = MessageDigest.getInstance("SHA-256")
            fun updateBlock(data: ByteArray) {
                digest.update(le64(data.size.toLong()))
                digest.update(data)
            }
            updateBlock(CLIENT_NAME)
            updateBlock(SERVER_NAME)
            updateBlock(clientMsg)
            updateBlock(myMessage)
            updateBlock(kBytes)
            updateBlock(passwordHash)
            return digest.digest()
        }
    }

    class PairingAesGcm(sharedKey: ByteArray) {
        private val aesKey: SecretKeySpec
        private var sendSeq = 0L
        private var recvSeq = 0L

        init {
            val mac = Mac.getInstance("HmacSHA256")
            mac.init(SecretKeySpec(ByteArray(32), "HmacSHA256"))
            val prk = mac.doFinal(sharedKey)

            mac.init(SecretKeySpec(prk, "HmacSHA256"))
            mac.update(HKDF_INFO)
            mac.update(0x01.toByte())
            val okm = mac.doFinal()
            aesKey = SecretKeySpec(okm.copyOfRange(0, 16), "AES")
        }

        fun encrypt(plaintext: ByteArray): ByteArray {
            val nonce = sequenceNonce(sendSeq++)
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(Cipher.ENCRYPT_MODE, aesKey, GCMParameterSpec(128, nonce))
            return cipher.doFinal(plaintext)
        }

        fun decrypt(ciphertext: ByteArray): ByteArray {
            val nonce = sequenceNonce(recvSeq++)
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(Cipher.DECRYPT_MODE, aesKey, GCMParameterSpec(128, nonce))
            return cipher.doFinal(ciphertext)
        }

        private fun sequenceNonce(seq: Long): ByteArray {
            val buf = ByteBuffer.allocate(12).order(ByteOrder.LITTLE_ENDIAN)
            buf.putLong(seq)
            buf.putInt(0)
            return buf.array()
        }
    }

    private fun pointAdd(a: ExtPoint, b: ExtPoint): ExtPoint {
        val aVal = a.y.subtract(a.x).multiply(b.y.subtract(b.x)).mod(P)
        val bVal = a.y.add(a.x).multiply(b.y.add(b.x)).mod(P)
        val cVal = a.t.multiply(TWO_D).multiply(b.t).mod(P)
        val dVal = a.z.shiftLeft(1).multiply(b.z).mod(P)
        val eVal = bVal.subtract(aVal).mod(P)
        val fVal = dVal.subtract(cVal).mod(P)
        val gVal = dVal.add(cVal).mod(P)
        val hVal = bVal.add(aVal).mod(P)
        return ExtPoint(
            x = eVal.multiply(fVal).mod(P),
            y = gVal.multiply(hVal).mod(P),
            z = fVal.multiply(gVal).mod(P),
            t = eVal.multiply(hVal).mod(P)
        )
    }

    private fun pointNegate(p: ExtPoint): ExtPoint =
        ExtPoint(p.x.negate().mod(P), p.y, p.z, p.t.negate().mod(P))

    private fun scalarMult(point: ExtPoint, scalar: BigInteger): ExtPoint {
        var acc = ExtPoint.IDENTITY
        var addend = point
        val bitLen = scalar.bitLength()
        for (i in 0 until bitLen) {
            if (scalar.testBit(i)) {
                acc = pointAdd(acc, addend)
            }
            addend = pointAdd(addend, addend)
        }
        return acc
    }

    private fun encodePoint(point: ExtPoint): ByteArray {
        val zInv = point.z.modInverse(P)
        val x = point.x.multiply(zInv).mod(P)
        val y = point.y.multiply(zInv).mod(P)
        val out = toLittleEndian32(y)
        if (x.testBit(0)) {
            out[31] = (out[31].toInt() or 0x80).toByte()
        }
        return out
    }

    private fun decodePoint(bytes: ByteArray): ExtPoint? {
        if (bytes.size != 32) return null
        val yBytes = bytes.copyOf()
        val xSign = (yBytes[31].toInt() ushr 7) and 1
        yBytes[31] = (yBytes[31].toInt() and 0x7F).toByte()
        val y = fromLittleEndian(yBytes)
        if (y >= P) return null
        val x = recoverX(y, xSign) ?: return null
        return ExtPoint(x, y, BigInteger.ONE, x.multiply(y).mod(P))
    }

    private fun recoverX(y: BigInteger, sign: Int): BigInteger? {
        val y2 = y.multiply(y).mod(P)
        val u = y2.subtract(BigInteger.ONE).mod(P)
        val v = D.multiply(y2).add(BigInteger.ONE).mod(P)
        val vInv = v.modInverse(P)
        val x2 = u.multiply(vInv).mod(P)
        if (x2 == BigInteger.ZERO) {
            return if (sign == 0) BigInteger.ZERO else null
        }
        var x = x2.modPow(P.add(BigInteger.valueOf(3)).shiftRight(3), P)
        if (x.multiply(x).mod(P) != x2) {
            x = x.multiply(SQRT_M1).mod(P)
            if (x.multiply(x).mod(P) != x2) return null
        }
        if ((x.testBit(0) && sign == 0) || (!x.testBit(0) && sign == 1)) {
            x = P.subtract(x)
        }
        return x
    }

    private fun fromLittleEndian(bytes: ByteArray): BigInteger {
        val be = bytes.reversedArray()
        return BigInteger(1, be)
    }

    private fun toLittleEndian32(value: BigInteger): ByteArray {
        val be = value.toByteArray()
        val out = ByteArray(32)
        var outIdx = 0
        for (i in be.indices.reversed()) {
            if (outIdx >= 32) break
            out[outIdx++] = be[i]
        }
        return out
    }

    private fun le64(value: Long): ByteArray =
        ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(value).array()

    private fun hexToBytes(hex: String): ByteArray =
        ByteArray(hex.length / 2) { i ->
            hex.substring(i * 2, i * 2 + 2).toInt(16).toByte()
        }
}
