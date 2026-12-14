package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.adb.Ed25519Spake2
import com.example.system.SystemProtectionHelper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.util.Locale

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `app name matches FCM Zero`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("FCM Zero", appName)
    }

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
    fun `donate tab is strictly region locked to Vietnam`() {
        val original = Locale.getDefault()
        try {
            Locale.setDefault(Locale.US)
            // Note: Resources.getSystem() may reflect host locale; verify Locale.US behavior if system is also non-VN
            if (android.content.res.Resources.getSystem().configuration.locales.get(0).country != "VN") {
                assertFalse(SystemProtectionHelper.isVietnamRegion())
            }
            Locale.setDefault(Locale.Builder().setLanguage("vi").setRegion("VN").build())
            assertTrue(SystemProtectionHelper.isVietnamRegion())
        } finally {
            Locale.setDefault(original)
        }
    }

    @Test
    fun `adb key manager creates valid rsa cert and 524 byte pubkey`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val manager = com.example.adb.AdbKeyManager(context)
        val creds = manager.getOrCreateCredentials()
        assertNotNull(creds.certificate)
        assertEquals(524, creds.adbPublicKeyBytes.size)
        assertTrue(creds.adbPublicKeyString.endsWith(" fcmzero@android"))
    }
}
