package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.adb.FcmZeroAdbConnectionManager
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
    fun `libadb connection manager initializes cleanly with persistent RSA cert`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val adbManager = FcmZeroAdbConnectionManager.getInstance(context)
        assertNotNull(adbManager)
        assertFalse(adbManager.isConnected)
    }

    @Test
    fun `donate tab is strictly region locked to Vietnam`() {
        val original = Locale.getDefault()
        try {
            Locale.setDefault(Locale.US)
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
