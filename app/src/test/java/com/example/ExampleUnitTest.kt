package com.example

import com.example.adb.AdbDiscoveryCoordinator
import com.example.adb.AdbEndpoint
import com.example.adb.Ed25519Spake2
import com.example.adb.NsdDiscoveryState
import com.example.ui.getAppStrings
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun `spake2 mutual handshake derives identical aes-gcm key and decrypts 8192-byte peer info`() {
        val exportedTlsKey = ByteArray(64) { (it * 7 + 3).toByte() }
        val passwordBytes = "482910".toByteArray(Charsets.UTF_8) + exportedTlsKey

        val client = Ed25519Spake2.Spake2ClientSession(passwordBytes)
        val server = Ed25519Spake2.Spake2ServerSession(passwordBytes)

        val clientMsg = client.getMyMessage()
        val serverMsg = server.getMyMessage()
        assertEquals(32, clientMsg.size)
        assertEquals(32, serverMsg.size)

        val clientSecret = client.processServerMessage(serverMsg)
        val serverSecret = server.processClientMessage(clientMsg)
        assertNotNull(clientSecret)
        assertNotNull(serverSecret)
        assertArrayEquals(clientSecret, serverSecret)

        val clientCipher = Ed25519Spake2.PairingAesGcm(clientSecret!!)
        val serverCipher = Ed25519Spake2.PairingAesGcm(serverSecret!!)

        val clientPeerInfo = ByteArray(8192)
        clientPeerInfo[0] = 0
        "fcmzero@android".toByteArray(Charsets.UTF_8).copyInto(clientPeerInfo, destinationOffset = 1)

        val encryptedFromClient = clientCipher.encrypt(clientPeerInfo)
        assertEquals(8192 + 16, encryptedFromClient.size)
        assertArrayEquals(clientPeerInfo, serverCipher.decrypt(encryptedFromClient))

        val serverPeerInfo = ByteArray(8192)
        serverPeerInfo[0] = 1
        "adbd@xiaomi".toByteArray(Charsets.UTF_8).copyInto(serverPeerInfo, destinationOffset = 1)

        val encryptedFromServer = serverCipher.encrypt(serverPeerInfo)
        assertArrayEquals(serverPeerInfo, clientCipher.decrypt(encryptedFromServer))
    }

    @Test
    fun `discovery coordinator overwrites and clears latestDiscoveredPort`() {
        AdbDiscoveryCoordinator.updateStateSnapshot(
            NsdDiscoveryState(
                isScanning = true,
                pairingEndpoint = AdbEndpoint("adb-pair", "127.0.0.1", 37111)
            )
        )
        assertEquals("127.0.0.1", AdbDiscoveryCoordinator.latestDiscoveredHost)
        assertEquals(37111, AdbDiscoveryCoordinator.latestDiscoveredPort)

        AdbDiscoveryCoordinator.updateStateSnapshot(
            NsdDiscoveryState(
                isScanning = true,
                pairingEndpoint = AdbEndpoint("adb-pair", "192.168.1.50", 42999)
            )
        )
        assertEquals("192.168.1.50", AdbDiscoveryCoordinator.latestDiscoveredHost)
        assertEquals(42999, AdbDiscoveryCoordinator.latestDiscoveredPort)

        AdbDiscoveryCoordinator.updateStateSnapshot(
            NsdDiscoveryState(
                isScanning = true,
                pairingEndpoint = null
            )
        )
        assertNull(AdbDiscoveryCoordinator.latestDiscoveredHost)
        assertNull(AdbDiscoveryCoordinator.latestDiscoveredPort)
    }

    @Test
    fun `localized strings support English, Vietnamese, and Shizuku backup labels`() {
        val en = getAppStrings(isVietnamese = false)
        val vi = getAppStrings(isVietnamese = true)
        assertEquals("FCM Zero", en.appTitle)
        assertEquals("FCM Zero", vi.appTitle)
        assertEquals("Connect via Shizuku (Backup)", en.shizukuFallbackButton)
        assertEquals("Kết nối qua Shizuku (Dự phòng)", vi.shizukuFallbackButton)
        assertTrue(en.applyFullFixButton(3).contains("3"))
        assertTrue(vi.applyFullFixButton(3).contains("3"))
    }

    @Test
    fun `direct reply pairing parser handles code only and port code formats`() {
        val codeOnly = AdbDiscoveryCoordinator.parsePairingReplyInput(
            rawInput = "482910",
            fallbackHost = "127.0.0.1",
            fallbackPort = 37451
        )
        assertNotNull(codeOnly)
        assertEquals("127.0.0.1", codeOnly?.host)
        assertEquals(37451, codeOnly?.port)
        assertEquals("482910", codeOnly?.code)

        val spaceSeparated = AdbDiscoveryCoordinator.parsePairingReplyInput(
            rawInput = "39124 654321",
            fallbackHost = "127.0.0.1",
            fallbackPort = null
        )
        assertNotNull(spaceSeparated)
        assertEquals(39124, spaceSeparated?.port)
        assertEquals("654321", spaceSeparated?.code)

        val colonSeparated = AdbDiscoveryCoordinator.parsePairingReplyInput(
            rawInput = "41234:112233",
            fallbackHost = "192.168.1.10",
            fallbackPort = null
        )
        assertNotNull(colonSeparated)
        assertEquals("192.168.1.10", colonSeparated?.host)
        assertEquals(41234, colonSeparated?.port)
        assertEquals("112233", colonSeparated?.code)

        assertNull(
            AdbDiscoveryCoordinator.parsePairingReplyInput(
                rawInput = "12345",
                fallbackHost = "127.0.0.1",
                fallbackPort = 37451
            )
        )
        assertNull(
            AdbDiscoveryCoordinator.parsePairingReplyInput(
                rawInput = "482910",
                fallbackHost = "127.0.0.1",
                fallbackPort = null
            )
        )
    }
}
