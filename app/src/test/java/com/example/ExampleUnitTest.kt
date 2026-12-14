package com.example

import com.example.adb.Ed25519Spake2
import com.example.ui.getAppStrings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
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
}
