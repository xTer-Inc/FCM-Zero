package com.example

import com.example.adb.AdbDiscoveryCoordinator
import com.example.adb.AdbEndpoint
import com.example.adb.FixExecutionSummary
import com.example.adb.NsdDiscoveryState
import com.example.system.SystemProtectionHelper
import com.example.system.VietnamRegionDetector
import com.example.ui.getAppStrings
import com.example.ui.screens.BANK_ACCOUNT_NAME
import com.example.ui.screens.BANK_ACCOUNT_NO
import com.example.ui.screens.BANK_BIN
import com.example.ui.screens.SUPPORTED_VIETQR_BANKS
import com.example.ui.screens.buildVietQrDeeplink
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Locale

class ExampleUnitTest {

    @Test
    fun `xiaomi startup runtime permissions include GET_INSTALLED_APPS`() {
        val perms = SystemProtectionHelper.getStartupRuntimePermissions().toList()
        assertTrue(perms.contains(SystemProtectionHelper.PERMISSION_GET_INSTALLED_APPS))
    }

    @Test
    fun `discovery coordinator overwrites, clears ports, and publishes fix summary`() {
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

        val summary = FixExecutionSummary(
            grantedPackages = listOf("com.xter.fcmzero", "com.google.android.gms"),
            logs = listOf("OK"),
            writeSecureSettingsGranted = true,
            wirelessAdbDisabledByShell = true
        )
        AdbDiscoveryCoordinator.publishFixSummary(summary)
        assertEquals(summary, AdbDiscoveryCoordinator.pendingFixSummary.value)
        AdbDiscoveryCoordinator.consumeFixSummary()
        assertNull(AdbDiscoveryCoordinator.pendingFixSummary.value)
    }

    @Test
    fun `localized strings support English, Vietnamese, Shizuku, and Xiaomi labels`() {
        val en = getAppStrings(isVietnamese = false)
        val vi = getAppStrings(isVietnamese = true)
        assertEquals("FCM Zero", en.appTitle)
        assertEquals("FCM Zero", vi.appTitle)
        assertEquals("Connect via Shizuku (Backup)", en.shizukuFallbackButton)
        assertEquals("Kết nối qua Shizuku (Dự phòng)", vi.shizukuFallbackButton)
        assertEquals("Grant Full System Permissions (Xiaomi)", en.grantXiaomiPermissionsButton)
        assertEquals("Cấp Full Quyền Hệ Thống (Xiaomi)", vi.grantXiaomiPermissionsButton)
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
        assertEquals(
            "com.google.android.apps.maps,com.zing.zalo,com.xter.fcmzero,com.google.android.gms,com.android.vending,com.facebook.orca",
            merged
        )

        val mergedFromNull = SystemProtectionHelper.mergeMilletPackages(
            existingRaw = "null",
            packagesToAdd = listOf("com.whatsapp")
        )
        assertEquals(
            "com.xter.fcmzero,com.google.android.gms,com.android.vending,com.whatsapp",
            mergedFromNull
        )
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
    fun `vietqr constants and deeplink builder produce expected format`() {
        assertEquals("970422", BANK_BIN)
        assertEquals("0394783249", BANK_ACCOUNT_NO)
        assertEquals("TRAN HUNG NGUYEN", BANK_ACCOUNT_NAME)
        assertEquals(10, SUPPORTED_VIETQR_BANKS.size)
        assertTrue(SUPPORTED_VIETQR_BANKS.any { it.bankId == "mb" })
        assertTrue(SUPPORTED_VIETQR_BANKS.any { it.bankId == "vcb" })
        assertTrue(SUPPORTED_VIETQR_BANKS.any { it.bankId == "momo" })
        assertTrue(SUPPORTED_VIETQR_BANKS.any { it.bankId == "zalopay" })

        val mbLink = buildVietQrDeeplink("mb")
        assertEquals(
            "https://dl.vietqr.io/pay?app=mb&ba=0394783249@970422&tn=Ung%20ho%20FCM%20Zero%20xTer",
            mbLink
        )
    }

    @Test
    fun `v130 strings reference MILLET_NO_RESTRICT_APP, setup note, and copyright footer`() {
        val en = getAppStrings(isVietnamese = false)
        val vi = getAppStrings(isVietnamese = true)
        assertTrue(en.currentWhitelistTitle.contains("MILLET_NO_RESTRICT_APP"))
        assertTrue(vi.currentWhitelistTitle.contains("MILLET_NO_RESTRICT_APP"))
        assertTrue(en.autoOverwriteMilletSuccessToast.contains("MILLET_NO_RESTRICT_APP"))
        assertTrue(vi.autoOverwriteMilletSuccessToast.contains("MILLET_NO_RESTRICT_APP"))
        assertTrue(vi.setupRestrictedNote.contains("Cho phép cài đặt bị hạn chế"))
        assertTrue(vi.quickTransferButton.contains("Chuyển khoản nhanh"))
        assertEquals("© 2026 xTer", en.copyrightFooter)
        assertEquals("© 2026 xTer", vi.copyrightFooter)
    }
}
