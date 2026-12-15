package com.example.adb

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

data class AdbShellResult(
    val command: String,
    val output: String,
    val success: Boolean
)

data class FixStepProgress(
    val stepIndex: Int,
    val totalSteps: Int,
    val currentLabel: String,
    val logs: List<String> = emptyList()
)

data class FixExecutionSummary(
    val grantedPackages: List<String>,
    val logs: List<String>,
    val writeSecureSettingsGranted: Boolean,
    val wirelessAdbDisabledByShell: Boolean,
    val error: String? = null,
    val securityDebuggingLocked: Boolean = false
)

class AdbTlsClient(context: Context) {

    companion object {
        private const val APP_PACKAGE = "com.xter.fcmzero"
        private const val GMS_PACKAGE = "com.google.android.gms"
        private const val VENDING_PACKAGE = "com.android.vending"
    }

    private val appContext = context.applicationContext
    private val adbManager: FcmZeroAdbConnectionManager
        get() = FcmZeroAdbConnectionManager.getInstance(appContext)

    suspend fun connect(host: String, port: Int): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            require(port in 1..65535) { "Invalid ADB port: $port" }
            adbManager.connectDevice(host.trim(), port)
        }
    }

    suspend fun executeShell(command: String): AdbShellResult = withContext(Dispatchers.IO) {
        adbManager.runShellCommand(command)
    }

    suspend fun applyFullFixAndSecureDevice(
        host: String,
        port: Int,
        selectedPackages: List<String>,
        onProgress: (FixStepProgress) -> Unit
    ): FixExecutionSummary = withContext(Dispatchers.IO) {
        val allPackages = (listOf(APP_PACKAGE, GMS_PACKAGE, VENDING_PACKAGE) + selectedPackages)
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .distinct()

        val logs = mutableListOf<String>()
        var writeSecureGranted = false
        var wirelessDisabled = false
        var securityLocked = false

        val totalSteps = 3 + allPackages.size + 1
        var stepCounter = 0

        try {
            onProgress(FixStepProgress(++stepCounter, totalSteps, "Connecting Wireless ADB $host:$port", logs.toList()))
            adbManager.connectDevice(host.trim(), port)
            logs += "Connected to $host:$port via libadb-android"

            onProgress(FixStepProgress(++stepCounter, totalSteps, "Reading & merging MILLET_NO_RESTRICT_APP", logs.toList()))
            adbManager.runShellCommand("cmd appops set $APP_PACKAGE WRITE_SETTINGS allow")

            val existingSystem = adbManager.runShellCommand("settings get system MILLET_NO_RESTRICT_APP")
                .takeIf { it.success }?.output
            val existingLocal = com.example.system.SystemProtectionHelper.readMilletNoRestrict(appContext)
            val combinedExisting = listOf(existingSystem, existingLocal)
                .flatMap { com.example.system.SystemProtectionHelper.parseMilletPackages(it) }
                .joinToString(",")
            val mergedPackages = com.example.system.SystemProtectionHelper.mergeMilletPackages(
                existingRaw = combinedExisting,
                packagesToAdd = allPackages
            )
            val directWriteOk = com.example.system.SystemProtectionHelper.writeMilletDirectly(appContext, mergedPackages)
            val shellPut = adbManager.runShellCommand("settings put system MILLET_NO_RESTRICT_APP '${mergedPackages}'")
            adbManager.runShellCommand("settings put system millet_no_restrict '${mergedPackages}'")
            adbManager.runShellCommand("settings put global millet_no_restrict '${mergedPackages}'")

            val readBack = adbManager.runShellCommand("settings get system MILLET_NO_RESTRICT_APP").output
            val count = com.example.system.SystemProtectionHelper.parseMilletPackages(readBack).size
            val isOk = directWriteOk.first || shellPut.success || count > 0
            logs += "MILLET_NO_RESTRICT_APP (Settings.System): ${if (isOk) "OK ($count packages)" else "WARN"}"

            onProgress(FixStepProgress(++stepCounter, totalSteps, "Granting WRITE_SECURE_SETTINGS to FCM Zero", logs.toList()))
            val secureRes = adbManager.runShellCommand("pm grant $APP_PACKAGE android.permission.WRITE_SECURE_SETTINGS")
            securityLocked = secureRes.output.contains("Neither user 2000", ignoreCase = true) ||
                secureRes.output.contains("SecurityException", ignoreCase = true)
            writeSecureGranted = secureRes.success && !securityLocked
            if (securityLocked) {
                logs += "SECURITY LOCK: ADB shell requires 'USB debugging (Security settings)' enabled in Developer Options!"
            } else {
                logs += "pm grant WRITE_SECURE_SETTINGS: ${if (writeSecureGranted) "GRANTED" else secureRes.output}"
            }

            for (pkg in allPackages) {
                onProgress(FixStepProgress(++stepCounter, totalSteps, "Configuring $pkg", logs.toList()))
                val cmdBatch = buildString {
                    append("dumpsys deviceidle whitelist +$pkg; ")
                    append("cmd appops set $pkg RUN_IN_BACKGROUND allow; ")
                    append("cmd appops set $pkg RUN_ANY_IN_BACKGROUND allow; ")
                    append("cmd appops set $pkg AUTO_START allow; ")
                    append("cmd appops set $pkg POST_NOTIFICATION allow; ")
                    append("pm grant $pkg android.permission.POST_NOTIFICATIONS 2>/dev/null; ")
                    append("cmd activity set-inactive $pkg false; ")
                    append("am set-standby-bucket $pkg active")
                }
                val pkgRes = adbManager.runShellCommand(cmdBatch)
                logs += "$pkg -> ${if (pkgRes.success) "Whitelisted & Active" else pkgRes.output}"
            }

            onProgress(FixStepProgress(++stepCounter, totalSteps, "Disabling Wireless ADB for Banking/VNeID safety", logs.toList()))
            val disableRes = adbManager.runShellCommand(
                "settings put global adb_enabled 0; settings put global adb_wifi_enabled 0"
            )
            wirelessDisabled = disableRes.success || disableRes.output.contains("closed", ignoreCase = true) ||
                disableRes.output.contains("EOF", ignoreCase = true)
            logs += "Security cleanup: adb_wifi_enabled=0, adb_enabled=0 sent & ADB disconnected"

            FixExecutionSummary(
                grantedPackages = allPackages,
                logs = logs.toList(),
                writeSecureSettingsGranted = writeSecureGranted,
                wirelessAdbDisabledByShell = wirelessDisabled,
                securityDebuggingLocked = securityLocked
            )
        } catch (t: Throwable) {
            logs += "Error: ${t.message}"
            FixExecutionSummary(
                grantedPackages = allPackages,
                logs = logs.toList(),
                writeSecureSettingsGranted = writeSecureGranted,
                wirelessAdbDisabledByShell = wirelessDisabled,
                error = t.message ?: "Connection failed"
            )
        } finally {
            close()
        }
    }

    fun close() {
        adbManager.safeDisconnect()
    }
}
