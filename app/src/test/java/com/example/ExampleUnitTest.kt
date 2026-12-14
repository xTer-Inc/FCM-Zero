package com.example

import com.example.adb.AdbDiscoveryCoordinator
import com.example.adb.Ed25519Spake2
import com.example.ui.getAppStrings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun `spake2 message generation and aes gcm roundtrip`() {
        val session = Ed25519Spake2.Spake2ClientSession("123456".toByteArray())
        val msg = session.getMyMessage()
        assertEquals(32, msg.size)

        val sharedKey = ByteArray(32) { it.toByte() }
        val sender = Ed25519Spake2.PairingAesGcm(sharedKey)
        val receiver = Ed25519Spake2.PairingAesGcm(sharedKey)
        val payload = "fcmzero@android".toByteArray()
        val encrypted = sender.encrypt(payload)
        val decrypted = receiver.decrypt(encrypted)
        assertEquals("fcmzero@android", String(decrypted))
    }

    @Test
    fun `localized strings support English and Vietnamese`() {
        val en = getAppStrings(isVietnamese = false)
        val vi = getAppStrings(isVietnamese = true)
        assertEquals("FCM Zero", en.appTitle)
        assertEquals("FCM Zero", vi.appTitle)
        assertNotNull(en.applyFullFixButton(3))
        assertNotNull(vi.applyFullFixButton(3))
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
