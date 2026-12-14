package com.example.adb

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.conscrypt.Conscrypt
import java.io.DataInputStream
import java.io.DataOutputStream
import java.net.InetSocketAddress
import java.nio.ByteBuffer
import java.nio.ByteOrder
import javax.net.ssl.SSLSocket

class AdbPairingClient(private val keyManager: AdbKeyManager) {

    companion object {
        private const val PROTOCOL_VERSION: Byte = 1
        private const val PACKET_SPAKE2_MSG: Byte = 0
        private const val PACKET_PEER_INFO: Byte = 1
        private const val PEER_INFO_SIZE = 8192
        private const val PEER_TYPE_ADB_RSA_PUB_KEY: Byte = 0
        private const val EXPORT_LABEL = "adb-label\u0000"
    }

    suspend fun pair(host: String, port: Int, pairingCode: String): Result<Unit> =
        withContext(Dispatchers.IO) {
            runCatching {
                val cleanCode = pairingCode.trim()
                require(cleanCode.length == 6 && cleanCode.all { it.isDigit() }) {
                    "Pairing code must be 6 digits"
                }

                val sslContext = keyManager.createSslContext()
                val socket = sslContext.socketFactory.createSocket() as SSLSocket
                socket.soTimeout = 15_000
                socket.connect(InetSocketAddress(host, port), 10_000)

                socket.use { tlsSocket ->
                    tlsSocket.startHandshake()

                    val exportedKey = Conscrypt.exportKeyingMaterial(
                        tlsSocket,
                        EXPORT_LABEL,
                        null,
                        64
                    ) ?: error("Failed to export TLS keying material")

                    val passwordBytes = cleanCode.toByteArray(Charsets.UTF_8) + exportedKey
                    val spake2 = Ed25519Spake2.Spake2ClientSession(passwordBytes)

                    val input = DataInputStream(tlsSocket.inputStream)
                    val output = DataOutputStream(tlsSocket.outputStream)

                    // 1. Exchange SPAKE2 messages
                    val clientMsg = spake2.getMyMessage()
                    writePacket(output, PACKET_SPAKE2_MSG, clientMsg)

                    val serverPacket = readPacket(input)
                    require(serverPacket.first == PACKET_SPAKE2_MSG) {
                        "Unexpected packet type during SPAKE2 handshake: ${serverPacket.first}"
                    }

                    val sharedSecret = spake2.processServerMessage(serverPacket.second)
                        ?: error("SPAKE2 key verification failed (check pairing code)")

                    val cipher = Ed25519Spake2.PairingAesGcm(sharedSecret)

                    // 2. Exchange encrypted PeerInfo (8192 bytes)
                    val creds = keyManager.getOrCreateCredentials()
                    val peerInfo = ByteArray(PEER_INFO_SIZE)
                    peerInfo[0] = PEER_TYPE_ADB_RSA_PUB_KEY
                    val pubKeyBytes = creds.adbPublicKeyString.toByteArray(Charsets.UTF_8)
                    val copyLen = minOf(pubKeyBytes.size, PEER_INFO_SIZE - 2)
                    System.arraycopy(pubKeyBytes, 0, peerInfo, 1, copyLen)

                    val encryptedPeerInfo = cipher.encrypt(peerInfo)
                    writePacket(output, PACKET_PEER_INFO, encryptedPeerInfo)

                    val peerReply = readPacket(input)
                    require(peerReply.first == PACKET_PEER_INFO) {
                        "Unexpected PeerInfo response type: ${peerReply.first}"
                    }
                    cipher.decrypt(peerReply.second)
                    Unit
                }
            }
        }

    private fun writePacket(out: DataOutputStream, type: Byte, payload: ByteArray) {
        val header = ByteBuffer.allocate(6).order(ByteOrder.BIG_ENDIAN)
        header.put(PROTOCOL_VERSION)
        header.put(type)
        header.putInt(payload.size)
        out.write(header.array())
        out.write(payload)
        out.flush()
    }

    private fun readPacket(input: DataInputStream): Pair<Byte, ByteArray> {
        val headerBytes = ByteArray(6)
        input.readFully(headerBytes)
        val header = ByteBuffer.wrap(headerBytes).order(ByteOrder.BIG_ENDIAN)
        val version = header.get()
        require(version == PROTOCOL_VERSION) { "Unsupported pairing version: $version" }
        val type = header.get()
        val payloadSize = header.int
        require(payloadSize in 1..65536) { "Invalid pairing payload size: $payloadSize" }
        val payload = ByteArray(payloadSize)
        input.readFully(payload)
        return type to payload
    }
}
