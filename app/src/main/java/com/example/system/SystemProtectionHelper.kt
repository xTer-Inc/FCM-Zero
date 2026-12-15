package com.example.system

import android.Manifest
import android.app.AppOpsManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.os.Process
import android.provider.Settings
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.content.ContextCompat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Locale

data class InstalledAppInfo(
    val packageName: String,
    val label: String,
    val iconBitmap: ImageBitmap?,
    val isSystemApp: Boolean
)

data class GmsDiagnosticStatus(
    val gmsInstalled: Boolean,
    val gsfInstalled: Boolean,
    val locationProviderReady: Boolean,
    val findMyDeviceReady: Boolean,
    val gmsWhitelistedInMillet: Boolean,
    val totalWhitelistedCount: Int
)

data class DeviceProtectionSnapshot(
    val fcmZeroWhitelisted: Boolean,
    val fcmZeroAutostartGranted: Boolean,
    val autostartCheckSupported: Boolean,
    val selfMaintenanceGranted: Boolean,
    val writeSettingsGranted: Boolean,
    val batteryOptimizationIgnored: Boolean,
    val automaticProtectionEnabled: Boolean,
    val requiredGmsItemsReady: Boolean,
    val persistentNotificationActive: Boolean,
    val rawMilletNoRestrict: String
) {
    val isOverallProtected: Boolean
        get() = fcmZeroWhitelisted && writeSettingsGranted && requiredGmsItemsReady

    val needsFirstLaunchSetup: Boolean
        get() = !writeSettingsGranted || !batteryOptimizationIgnored
}

object SystemProtectionHelper {

    const val APP_PACKAGE = "com.xter.fcmzero"
    const val GMS_PACKAGE = "com.google.android.gms"
    const val VENDING_PACKAGE = "com.android.vending"
    const val GSF_PACKAGE = "com.google.android.gsf"
    const val ADM_PACKAGE = "com.google.android.apps.adm"
    const val LOCATION_PACKAGE = "com.google.android.location"
    const val FUSED_LOCATION_PACKAGE = "com.android.location.fused"

    const val MILLET_KEY = "MILLET_NO_RESTRICT_APP"
    const val LEGACY_MILLET_KEY = "millet_no_restrict"

    val FCM_HEARTBEAT_ACTIONS = listOf(
        "com.google.android.intent.action.GTALK_HEARTBEAT",
        "com.google.android.intent.action.MCS_MCS_CONNECTION_SERVICE",
        "com.google.android.intent.action.MCS_MCS_CONNECTION_SERVICE_STARTED",
        "com.google.android.gms.gcm.ACTION_CHECK_QUEUE",
        "com.google.android.c2dm.intent.REGISTER"
    )

    val BASE_MILLET_PACKAGES = listOf(
        APP_PACKAGE,
        GMS_PACKAGE,
        "com.google.android.gms.persistent",
        GSF_PACKAGE,
        LOCATION_PACKAGE,
        FUSED_LOCATION_PACKAGE,
        ADM_PACKAGE,
        "com.google.android.apps.maps",
        VENDING_PACKAGE,
        "io.github.muntashirakon.setedit",
        "com.github.android",
        "com.google.android.googlequicksearchbox",
        "com.hhglass.widget",
        "com.ddut.e_dut",
        "vn.stttt.hues",
        "com.vnid",
        "com.vietinbank.ipay",
        "com.facebook.orca",
        "com.zing.zalo",
        "com.google.android.apps.bard",
        "com.mbmobile"
    )

    fun isXiaomiDevice(): Boolean {
        val manufacturer = Build.MANUFACTURER.orEmpty().lowercase(Locale.ROOT)
        val brand = Build.BRAND.orEmpty().lowercase(Locale.ROOT)
        return manufacturer.contains("xiaomi") ||
            manufacturer.contains("redmi") ||
            manufacturer.contains("poco") ||
            brand.contains("xiaomi") ||
            brand.contains("redmi") ||
            brand.contains("poco")
    }

    fun getStartupRuntimePermissions(): Array<String> {
        val list = mutableListOf<String>()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            list.add(Manifest.permission.POST_NOTIFICATIONS)
        }
        return list.toTypedArray()
    }

    fun hasWriteSettings(context: Context): Boolean =
        runCatching { Settings.System.canWrite(context) }.getOrDefault(false)

    fun hasWriteSecureSettings(context: Context): Boolean =
        ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.WRITE_SECURE_SETTINGS
        ) == PackageManager.PERMISSION_GRANTED

    fun canSelfMaintainWhitelist(context: Context): Boolean =
        hasWriteSettings(context) || hasWriteSecureSettings(context)

    fun openManageWriteSettings(context: Context): Boolean {
        val intent = Intent(
            Settings.ACTION_MANAGE_WRITE_SETTINGS,
            Uri.parse("package:${context.packageName}")
        ).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return runCatching {
            context.startActivity(intent)
            true
        }.getOrDefault(false)
    }

    fun isBatteryOptimizationIgnored(context: Context): Boolean {
        val pm = context.getSystemService(Context.POWER_SERVICE) as? PowerManager ?: return false
        return pm.isIgnoringBatteryOptimizations(context.packageName)
    }

    fun requestIgnoreBatteryOptimizations(context: Context): Boolean {
        val intent = Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS).apply {
            data = Uri.parse("package:${context.packageName}")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return runCatching {
            context.startActivity(intent)
            true
        }.getOrDefault(false)
    }

    fun isVietnamRegion(): Boolean = VietnamRegionDetector.isVietnamLocale()

    fun parseMilletPackages(raw: String?): List<String> =
        raw.orEmpty()
            .split(',')
            .map { it.trim() }
            .filter { it.isNotEmpty() && !it.equals("null", ignoreCase = true) }
            .distinct()

    fun mergeMilletPackages(
        existingRaw: String?,
        packagesToAdd: Collection<String>
    ): String {
        val existing = parseMilletPackages(existingRaw)
        val combined = (BASE_MILLET_PACKAGES + existing + packagesToAdd)
            .map { it.trim() }
            .filter { it.isNotEmpty() && !it.equals("null", ignoreCase = true) }
        return combined.distinct().joinToString(",")
    }

    fun readMilletNoRestrict(context: Context): String {
        val cr = context.contentResolver
        val candidates = listOfNotNull(
            runCatching { Settings.System.getString(cr, MILLET_KEY) }.getOrNull(),
            runCatching { Settings.Secure.getString(cr, MILLET_KEY) }.getOrNull(),
            runCatching { Settings.Global.getString(cr, MILLET_KEY) }.getOrNull(),
            runCatching { Settings.System.getString(cr, LEGACY_MILLET_KEY) }.getOrNull(),
            runCatching { Settings.Secure.getString(cr, LEGACY_MILLET_KEY) }.getOrNull(),
            runCatching { Settings.Global.getString(cr, LEGACY_MILLET_KEY) }.getOrNull()
        )
        return candidates.firstOrNull { !it.isNullOrBlank() && !it.equals("null", ignoreCase = true) } ?: ""
    }

    fun enforceMilletWhitelistLocally(context: Context, selectedPackages: Set<String>): Boolean {
        val writeSettingsGranted = hasWriteSettings(context)
        val writeSecureGranted = hasWriteSecureSettings(context)
        if (!writeSettingsGranted && !writeSecureGranted) return false

        val cr = context.contentResolver
        val currentSystemRaw = runCatching { Settings.System.getString(cr, MILLET_KEY) }.getOrNull().orEmpty()
        val existingRaw = if (currentSystemRaw.isNotBlank() && !currentSystemRaw.equals("null", ignoreCase = true)) {
            currentSystemRaw
        } else {
            readMilletNoRestrict(context)
        }
        val merged = mergeMilletPackages(existingRaw, selectedPackages)
        if (currentSystemRaw == merged) {
            return true
        }

        var systemOk = false
        if (writeSettingsGranted) {
            systemOk = runCatching { Settings.System.putString(cr, MILLET_KEY, merged) }.getOrDefault(false)
            runCatching { Settings.System.putString(cr, LEGACY_MILLET_KEY, merged) }
        }
        var secureFallbackOk = false
        if (writeSecureGranted) {
            val sOk = runCatching { Settings.System.putString(cr, MILLET_KEY, merged) }.getOrDefault(false)
            val gOk = runCatching { Settings.Global.putString(cr, LEGACY_MILLET_KEY, merged) }.getOrDefault(false)
            secureFallbackOk = sOk || gOk
        }
        return systemOk || secureFallbackOk
    }

    fun togglePackageInMillet(
        context: Context,
        pkg: String,
        currentSelection: Set<String>
    ): Pair<Boolean, Set<String>> {
        val currentMillet = parseMilletPackages(readMilletNoRestrict(context)).toSet()
        val wasChecked = currentSelection.contains(pkg) || currentMillet.contains(pkg)
        val nextSelection = if (wasChecked) {
            currentSelection - pkg
        } else {
            currentSelection + pkg
        }

        val writeSettingsGranted = hasWriteSettings(context)
        val writeSecureGranted = hasWriteSecureSettings(context)
        if (!writeSettingsGranted && !writeSecureGranted) {
            return false to nextSelection
        }

        val existingWithoutRemoved = if (wasChecked) {
            currentMillet.filterNot { it == pkg }.joinToString(",")
        } else {
            readMilletNoRestrict(context)
        }
        val merged = mergeMilletPackages(existingWithoutRemoved, nextSelection)
        val (ok, _) = writeMilletDirectly(context, merged)
        return ok to nextSelection
    }

    fun writeMilletDirectly(context: Context, mergedPackages: String): Pair<Boolean, Int> {
        val cr = context.contentResolver
        runCatching { Settings.System.putString(cr, MILLET_KEY, mergedPackages) }
        runCatching { Settings.System.putString(cr, LEGACY_MILLET_KEY, mergedPackages) }
        runCatching { Settings.Global.putString(cr, LEGACY_MILLET_KEY, mergedPackages) }
        val readBack = runCatching { Settings.System.getString(cr, MILLET_KEY) }.getOrNull() ?: readMilletNoRestrict(context)
        val count = parseMilletPackages(readBack).size
        val success = !readBack.isNullOrBlank() && readBack.contains(APP_PACKAGE)
        return success to count
    }

    fun checkMiuiAutostart(context: Context): Pair<Boolean, Boolean> {
        return runCatching {
            val appOps = context.getSystemService(Context.APP_OPS_SERVICE) as AppOpsManager
            val method = appOps.javaClass.getMethod(
                "checkOpNoThrow",
                Int::class.javaPrimitiveType,
                Int::class.javaPrimitiveType,
                String::class.java
            )
            val mode = method.invoke(appOps, 10008, Process.myUid(), context.packageName) as Int
            true to (mode == AppOpsManager.MODE_ALLOWED)
        }.getOrElse {
            false to false
        }
    }

    fun getProtectionSnapshot(
        context: Context,
        autoProtectionEnabled: Boolean,
        persistentNotificationActive: Boolean
    ): DeviceProtectionSnapshot {
        val rawMillet = readMilletNoRestrict(context)
        val entries = parseMilletPackages(rawMillet).toSet()
        val batteryIgnored = isBatteryOptimizationIgnored(context)
        val writeSettings = hasWriteSettings(context)
        val fcmZeroWhitelisted = batteryIgnored || entries.contains(APP_PACKAGE)
        val (autostartSupported, autostartGranted) = checkMiuiAutostart(context)
        val selfMaint = writeSettings || hasWriteSecureSettings(context)
        val gmsReady = entries.contains(GMS_PACKAGE) && entries.contains(VENDING_PACKAGE)

        return DeviceProtectionSnapshot(
            fcmZeroWhitelisted = fcmZeroWhitelisted,
            fcmZeroAutostartGranted = autostartGranted,
            autostartCheckSupported = autostartSupported,
            selfMaintenanceGranted = selfMaint,
            writeSettingsGranted = writeSettings,
            batteryOptimizationIgnored = batteryIgnored,
            automaticProtectionEnabled = autoProtectionEnabled,
            requiredGmsItemsReady = gmsReady,
            persistentNotificationActive = persistentNotificationActive,
            rawMilletNoRestrict = rawMillet
        )
    }

    suspend fun getInstalledLaunchableApps(context: Context): List<InstalledAppInfo> =
        withContext(Dispatchers.IO) {
            val pm = context.packageManager
            val mainIntent = Intent(Intent.ACTION_MAIN, null).apply {
                addCategory(Intent.CATEGORY_LAUNCHER)
            }
            val resolveInfos = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                pm.queryIntentActivities(mainIntent, PackageManager.ResolveInfoFlags.of(0L))
            } else {
                @Suppress("DEPRECATION")
                pm.queryIntentActivities(mainIntent, 0)
            }

            val seen = HashSet<String>()
            resolveInfos.mapNotNull { info ->
                val pkg = info.activityInfo?.packageName ?: return@mapNotNull null
                if (pkg == context.packageName || !seen.add(pkg)) return@mapNotNull null
                val appInfo = info.activityInfo.applicationInfo
                val isSys = (appInfo.flags and ApplicationInfo.FLAG_SYSTEM) != 0 &&
                    (appInfo.flags and ApplicationInfo.FLAG_UPDATED_SYSTEM_APP) == 0
                val label = runCatching { info.loadLabel(pm).toString() }.getOrDefault(pkg)
                val iconBitmap = runCatching { drawableToImageBitmap(info.loadIcon(pm)) }.getOrNull()
                InstalledAppInfo(
                    packageName = pkg,
                    label = label,
                    iconBitmap = iconBitmap,
                    isSystemApp = isSys
                )
            }.sortedWith(compareBy<InstalledAppInfo> { it.isSystemApp }.thenBy { it.label.lowercase(Locale.getDefault()) })
        }

    private fun drawableToImageBitmap(drawable: Drawable?): ImageBitmap? {
        if (drawable == null) return null
        if (drawable is BitmapDrawable && drawable.bitmap != null) {
            return drawable.bitmap.asImageBitmap()
        }
        val size = 72
        val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        drawable.setBounds(0, 0, canvas.width, canvas.height)
        drawable.draw(canvas)
        return bitmap.asImageBitmap()
    }

    fun wakeFcmNow(context: Context): Int {
        var sentCount = 0
        FCM_HEARTBEAT_ACTIONS.forEach { action ->
            runCatching {
                context.sendBroadcast(Intent(action).apply {
                    setPackage(GMS_PACKAGE)
                })
                sentCount++
            }
            runCatching {
                context.sendBroadcast(Intent(action))
            }
        }
        return sentCount
    }

    fun checkGmsAndLocationStatus(context: Context): GmsDiagnosticStatus {
        val pm = context.packageManager
        val gmsInstalled = runCatching { pm.getPackageInfo(GMS_PACKAGE, 0) != null }.getOrDefault(false)
        val gsfInstalled = runCatching { pm.getPackageInfo(GSF_PACKAGE, 0) != null }.getOrDefault(false)
        val locationProviderReady = runCatching {
            pm.getPackageInfo(LOCATION_PACKAGE, 0) != null || pm.getPackageInfo(FUSED_LOCATION_PACKAGE, 0) != null
        }.getOrDefault(false)
        val findMyDeviceReady = runCatching { pm.getPackageInfo(ADM_PACKAGE, 0) != null }.getOrDefault(false)

        val currentMillet = readMilletNoRestrict(context)
        val packages = parseMilletPackages(currentMillet)
        val gmsWhitelisted = packages.contains(GMS_PACKAGE) && packages.contains(VENDING_PACKAGE)

        return GmsDiagnosticStatus(
            gmsInstalled = gmsInstalled,
            gsfInstalled = gsfInstalled,
            locationProviderReady = locationProviderReady,
            findMyDeviceReady = findMyDeviceReady,
            gmsWhitelistedInMillet = gmsWhitelisted,
            totalWhitelistedCount = packages.size
        )
    }

    fun launchFcmDiagnostics(context: Context): Boolean {
        // Fire heartbeats first safely
        wakeFcmNow(context)

        val candidates = listOf(
            Intent().apply {
                component = ComponentName(GMS_PACKAGE, "com.google.android.gms.gcm.GcmDiagnostics")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            },
            Intent("android.settings.GCM_DIAGNOSTICS").apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            },
            Intent(Intent.ACTION_VIEW, Uri.parse("https://fcm.googleapis.com")).apply {
                setPackage(GMS_PACKAGE)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            },
            Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                data = Uri.parse("package:$GMS_PACKAGE")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        )
        for (intent in candidates) {
            val launched = runCatching {
                context.startActivity(intent)
                true
            }.getOrDefault(false)
            if (launched) return true
        }
        return false
    }

    fun openGmsBatteryAndLocationSettings(context: Context): Boolean {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.parse("package:$GMS_PACKAGE")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return runCatching {
            context.startActivity(intent)
            true
        }.getOrDefault(false)
    }

    fun openAppDetailsSettings(context: Context, packageName: String): Boolean {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.parse("package:$packageName")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return runCatching {
            context.startActivity(intent)
            true
        }.getOrDefault(false)
    }

    fun openMiuiAutostartSettings(context: Context) {
        val intents = listOf(
            Intent().apply {
                component = ComponentName(
                    "com.miui.securitycenter",
                    "com.miui.permcenter.autostart.AutoStartManagementActivity"
                )
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            },
            Intent("miui.intent.action.OP_AUTO_START").apply {
                addCategory(Intent.CATEGORY_DEFAULT)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            },
            Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                data = Uri.parse("package:${context.packageName}")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        )
        for (intent in intents) {
            if (runCatching { context.startActivity(intent); true }.getOrDefault(false)) {
                return
            }
        }
    }
}
