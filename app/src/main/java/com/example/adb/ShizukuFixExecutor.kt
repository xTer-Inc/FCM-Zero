package com.example.adb

import android.content.ComponentName
import android.content.Context
import android.content.ServiceConnection
import android.content.pm.PackageManager
import android.os.IBinder
import com.example.BuildConfig
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import rikka.shizuku.Shizuku

data class ShizukuStatus(
    val isServiceRunning: Boolean = false,
    val isPermissionGranted: Boolean = false,
    val isInstalled: Boolean = false
)

class ShizukuFixExecutor(private val context: Context) {

    companion object {
        const val SHIZUKU_PACKAGE = "moe.shizuku.privileged.api"
        const val REQUEST_CODE_SHIZUKU = 4102
        private const val APP_PACKAGE = "com.xter.fcmzero"
        private const val GMS_PACKAGE = "com.google.android.gms"
        private const val VENDING_PACKAGE = "com.android.vending"
    }

    fun getStatus(): ShizukuStatus {
        val installed = runCatching {
            context.packageManager.getPackageInfo(SHIZUKU_PACKAGE, 0)
            true
        }.getOrDefault(false)

        val alive = runCatching { Shizuku.pingBinder() }.getOrDefault(false)
        val granted = if (alive) {
            runCatching {
                if (Shizuku.isPreV11()) {
                    false
                } else {
                    Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED
                }
            }.getOrDefault(false)
        } else {
            false
        }

        return ShizukuStatus(
            isServiceRunning = alive,
            isPermissionGranted = granted,
            isInstalled = installed
        )
    }

    fun requestPermission(): Boolean {
        return runCatching {
            if (!Shizuku.pingBinder() || Shizuku.isPreV11()) return false
            if (Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED) return true
            Shizuku.requestPermission(REQUEST_CODE_SHIZUKU)
            true
        }.getOrDefault(false)
    }

    suspend fun applyFullFixViaShizuku(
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
        val totalSteps = 3 + allPackages.size + 1
        var stepCounter = 0

        val serviceArgs = Shizuku.UserServiceArgs(
            ComponentName(context.packageName, ShizukuShellUserService::class.java.name)
        )
            .daemon(false)
            .processNameSuffix("shizuku_shell")
            .debuggable(BuildConfig.DEBUG)
            .version(BuildConfig.VERSION_CODE)

        val boundService = CompletableDeferred<IShizukuShellService>()
        val connection = object : ServiceConnection {
            override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
                val iface = IShizukuShellService.Stub.asInterface(service)
                if (iface != null) {
                    boundService.complete(iface)
                } else {
                    boundService.completeExceptionally(IllegalStateException("Null Shizuku UserService binder"))
                }
            }

            override fun onServiceDisconnected(name: ComponentName?) {
                if (!boundService.isCompleted) {
                    boundService.completeExceptionally(IllegalStateException("Shizuku UserService disconnected"))
                }
            }
        }

        try {
            onProgress(FixStepProgress(++stepCounter, totalSteps, "Connecting via Shizuku Binder", logs.toList()))
            Shizuku.bindUserService(serviceArgs, connection)
            val shell = withTimeout(10_000L) { boundService.await() }
            logs += "Connected to Shizuku privileged shell"

            fun runCmd(cmd: String): AdbShellResult {
                val raw = shell.exec(cmd)
                val idx = raw.indexOf('\n')
                val code = if (idx >= 0) raw.substring(0, idx).toIntOrNull() ?: -1 else raw.toIntOrNull() ?: -1
                val output = if (idx >= 0) raw.substring(idx + 1).trim() else ""
                return AdbShellResult(cmd, output, code == 0)
            }

            onProgress(FixStepProgress(++stepCounter, totalSteps, "Reading & merging MILLET_NO_RESTRICT_APP", logs.toList()))
            runCmd("cmd appops set $APP_PACKAGE WRITE_SETTINGS allow")

            val existingSystem = runCmd("settings get system MILLET_NO_RESTRICT_APP")
                .takeIf { it.success }?.output
            val existingLocal = com.example.system.SystemProtectionHelper.readMilletNoRestrict(context)
            val combinedExisting = listOf(existingSystem, existingLocal)
                .flatMap { com.example.system.SystemProtectionHelper.parseMilletPackages(it) }
                .joinToString(",")
            val mergedPackages = com.example.system.SystemProtectionHelper.mergeMilletPackages(
                existingRaw = combinedExisting,
                packagesToAdd = allPackages
            )
            val directWriteOk = com.example.system.SystemProtectionHelper.writeMilletDirectly(context, mergedPackages)
            val shellPut = runCmd("settings put system MILLET_NO_RESTRICT_APP '${mergedPackages}'")
            runCmd("settings put system millet_no_restrict '${mergedPackages}'")
            runCmd("settings put global millet_no_restrict '${mergedPackages}'")

            val readBack = runCmd("settings get system MILLET_NO_RESTRICT_APP").output
            val count = com.example.system.SystemProtectionHelper.parseMilletPackages(readBack).size
            val isOk = directWriteOk.first || shellPut.success || count > 0
            logs += "MILLET_NO_RESTRICT_APP (Settings.System): ${if (isOk) "OK ($count packages)" else "WARN"}"

            onProgress(FixStepProgress(++stepCounter, totalSteps, "Granting WRITE_SECURE_SETTINGS to FCM Zero", logs.toList()))
            val secureRes = runCmd("pm grant $APP_PACKAGE android.permission.WRITE_SECURE_SETTINGS")
            val securityLocked = secureRes.output.contains("Neither user 2000", ignoreCase = true) ||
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
                val pkgRes = runCmd(cmdBatch)
                logs += "$pkg -> ${if (pkgRes.success) "Whitelisted & Active" else pkgRes.output}"
            }

            onProgress(FixStepProgress(++stepCounter, totalSteps, "Securing Wireless ADB for Banking/VNeID", logs.toList()))
            val adbOff = runCmd("settings put global adb_enabled 0; settings put global adb_wifi_enabled 0")
            wirelessDisabled = adbOff.success
            logs += "Security cleanup: adb_wifi_enabled=0, adb_enabled=0 sent via Shizuku"

            FixExecutionSummary(
                grantedPackages = allPackages,
                logs = logs.toList(),
                writeSecureSettingsGranted = writeSecureGranted,
                wirelessAdbDisabledByShell = wirelessDisabled,
                securityDebuggingLocked = securityLocked
            )
        } catch (t: Throwable) {
            logs += "Shizuku Error: ${t.message}"
            FixExecutionSummary(
                grantedPackages = allPackages,
                logs = logs.toList(),
                writeSecureSettingsGranted = writeSecureGranted,
                wirelessAdbDisabledByShell = wirelessDisabled,
                error = t.message ?: "Shizuku execution failed"
            )
        } finally {
            runCatching { Shizuku.unbindUserService(serviceArgs, connection, true) }
        }
    }
}
