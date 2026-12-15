package com.example

import com.example.setedit.SettingItem
import com.example.setedit.SettingTable
import com.example.system.SystemProtectionHelper
import com.example.system.VietnamRegionDetector
import com.example.ui.AppLanguage
import com.example.ui.getAppStrings
import com.example.ui.screens.BANK_ACCOUNT_NAME
import com.example.ui.screens.BANK_ACCOUNT_NO
import com.example.ui.screens.BANK_BIN
import com.example.ui.screens.TRANSFER_APP_OPTIONS
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Locale

class ExampleUnitTest {

    @Test
    fun `clean SetEdit startup runtime permissions exclude dangerous and restricted permissions`() {
        val perms = SystemProtectionHelper.getStartupRuntimePermissions().toList()
        // Must NOT declare GET_INSTALLED_APPS or SYSTEM_ALERT_WINDOW at startup runtime
        assertFalse(perms.contains("com.android.permission.GET_INSTALLED_APPS"))
        assertFalse(perms.contains("android.permission.SYSTEM_ALERT_WINDOW"))
    }

    @Test
    fun `setEdit repository models table types and items correctly`() {
        assertEquals("System", SettingTable.SYSTEM.title)
        assertEquals("Global", SettingTable.GLOBAL.title)
        assertEquals("Secure", SettingTable.SECURE.title)

        val item = SettingItem(
            name = SystemProtectionHelper.MILLET_KEY,
            value = "com.xter.fcmzero,com.google.android.gms",
            table = SettingTable.SYSTEM
        )
        assertEquals("MILLET_NO_RESTRICT_APP", item.name)
        assertEquals(SettingTable.SYSTEM, item.table)
        assertTrue(item.value.contains("com.xter.fcmzero"))
    }

    @Test
    fun `base millet packages contain all essential Google GMS, Location, Adm, and SetEdit packages`() {
        val base = SystemProtectionHelper.BASE_MILLET_PACKAGES
        assertTrue(base.contains(SystemProtectionHelper.APP_PACKAGE))
        assertTrue(base.contains(SystemProtectionHelper.GMS_PACKAGE))
        assertTrue(base.contains("com.google.android.gms.persistent"))
        assertTrue(base.contains(SystemProtectionHelper.GSF_PACKAGE))
        assertTrue(base.contains(SystemProtectionHelper.LOCATION_PACKAGE))
        assertTrue(base.contains(SystemProtectionHelper.FUSED_LOCATION_PACKAGE))
        assertTrue(base.contains(SystemProtectionHelper.ADM_PACKAGE))
        assertTrue(base.contains("com.google.android.apps.maps"))
        assertTrue(base.contains(SystemProtectionHelper.VENDING_PACKAGE))
        assertTrue(base.contains("io.github.muntashirakon.setedit"))
        assertTrue(base.contains("com.github.android"))
    }

    @Test
    fun `millet whitelist parser and merger preserve existing packages`() {
        assertEquals("MILLET_NO_RESTRICT_APP", SystemProtectionHelper.MILLET_KEY)

        val parsed = SystemProtectionHelper.parseMilletPackages(
            "com.google.android.apps.maps, com.zing.zalo , null, , com.zing.zalo"
        )
        assertEquals(listOf("com.google.android.apps.maps", "com.zing.zalo"), parsed)

        val merged = SystemProtectionHelper.mergeMilletPackages(
            existingRaw = "com.google.android.apps.maps, com.zing.zalo",
            packagesToAdd = listOf("com.facebook.orca", "com.zing.zalo", "  ")
        )
        val mergedList = SystemProtectionHelper.parseMilletPackages(merged)
        assertTrue(mergedList.contains("io.github.muntashirakon.setedit"))
        assertTrue(mergedList.contains("com.google.android.gms"))
        assertTrue(mergedList.contains("com.xter.fcmzero"))
        assertTrue(mergedList.contains("com.facebook.orca"))
        assertTrue(mergedList.contains("com.zing.zalo"))
        assertTrue(mergedList.contains("com.google.android.apps.maps"))

        val mergedFromNull = SystemProtectionHelper.mergeMilletPackages(
            existingRaw = "null",
            packagesToAdd = listOf("com.whatsapp")
        )
        val nullList = SystemProtectionHelper.parseMilletPackages(mergedFromNull)
        assertTrue(nullList.contains("com.xter.fcmzero"))
        assertTrue(nullList.contains("com.google.android.gms"))
        assertTrue(nullList.contains("com.whatsapp"))
    }

    @Test
    fun `vietnam region detector identifies VN country codes and locales`() {
        assertTrue(VietnamRegionDetector.isCountryCodeVietnam("vn"))
        assertTrue(VietnamRegionDetector.isCountryCodeVietnam(" VN "))
        assertFalse(VietnamRegionDetector.isCountryCodeVietnam("US"))
        assertFalse(VietnamRegionDetector.isCountryCodeVietnam(null))

        assertTrue(
            VietnamRegionDetector.isAnyLocaleVietnam(
                listOf(
                    Locale.US,
                    Locale.Builder().setLanguage("en").setRegion("VN").build()
                )
            )
        )
        assertTrue(
            VietnamRegionDetector.isAnyLocaleVietnam(
                listOf(Locale.Builder().setLanguage("vi").setRegion("US").build())
            )
        )
        assertFalse(VietnamRegionDetector.isAnyLocaleVietnam(listOf(Locale.US, Locale.JAPAN)))
    }

    @Test
    fun `vietqr constants and transfer app options produce expected format`() {
        assertEquals("970422", BANK_BIN)
        assertEquals("0394783249", BANK_ACCOUNT_NO)
        assertEquals("TRAN HUNG NGUYEN", BANK_ACCOUNT_NAME)
        assertEquals(11, TRANSFER_APP_OPTIONS.size)
        assertTrue(TRANSFER_APP_OPTIONS.any { it.packageName == "com.mbmobile" })
        assertTrue(TRANSFER_APP_OPTIONS.any { it.packageName == "com.VCB" })
        assertTrue(TRANSFER_APP_OPTIONS.any { it.packageName == "com.mservice.momotransfer" })
        assertTrue(TRANSFER_APP_OPTIONS.any { it.packageName == "vn.com.vng.zalopay" })
    }

    @Test
    fun `v136 localized strings support 8 languages and new SetEdit and FCM diagnostic features`() {
        val languages = AppLanguage.values()
        assertEquals(8, languages.size)

        for (lang in languages) {
            val strings = getAppStrings(lang)
            assertEquals("FCM Zero", strings.appTitle)
            assertEquals("© 2026 xTer", strings.copyrightFooter)
            assertNotNull(strings.tabHome)
            assertNotNull(strings.tabSetEdit)
            assertNotNull(strings.tabDevice)
            assertNotNull(strings.tabDonate)
            assertNotNull(strings.fcmDiagnosticsCardTitle)
            assertNotNull(strings.setEditTitle)
        }

        val en = getAppStrings(AppLanguage.EN)
        val vi = getAppStrings(AppLanguage.VI)
        assertEquals("SetEdit", en.tabSetEdit)
        assertEquals("SetEdit", vi.tabSetEdit)
        assertTrue(en.fcmDiagnosticsCardTitle.contains("FCM"))
        assertTrue(vi.fcmDiagnosticsCardTitle.contains("FCM"))
        assertTrue(en.currentWhitelistTitle.contains("MILLET_NO_RESTRICT_APP"))
        assertTrue(vi.currentWhitelistTitle.contains("MILLET_NO_RESTRICT_APP"))
        assertTrue(vi.setupRestrictedNote.contains("Cho phép cài đặt bị hạn chế"))
    }

    @Test
    fun `fcm keep alive defines all reference heartbeat broadcast intents`() {
        val actions = SystemProtectionHelper.FCM_HEARTBEAT_ACTIONS
        assertTrue(actions.contains("com.google.android.intent.action.GTALK_HEARTBEAT"))
        assertTrue(actions.contains("com.google.android.intent.action.MCS_MCS_CONNECTION_SERVICE"))
        assertTrue(actions.contains("com.google.android.intent.action.MCS_MCS_CONNECTION_SERVICE_STARTED"))
        assertTrue(actions.contains("com.google.android.gms.gcm.ACTION_CHECK_QUEUE"))
        assertTrue(actions.contains("com.google.android.c2dm.intent.REGISTER"))
    }
}
