package com.example.setedit

import android.content.Context
import android.net.Uri
import android.provider.Settings
import com.example.system.SystemProtectionHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

enum class SettingTable(val title: String) {
    SYSTEM("System"),
    GLOBAL("Global"),
    SECURE("Secure")
}

data class SettingItem(
    val name: String,
    val value: String,
    val table: SettingTable
)

object SetEditRepository {

    private val SYSTEM_URI: Uri = Settings.System.CONTENT_URI
    private val GLOBAL_URI: Uri = Settings.Global.CONTENT_URI
    private val SECURE_URI: Uri = Settings.Secure.CONTENT_URI

    suspend fun loadSettings(context: Context, table: SettingTable): List<SettingItem> =
        withContext(Dispatchers.IO) {
            val cr = context.contentResolver
            val uri = when (table) {
                SettingTable.SYSTEM -> SYSTEM_URI
                SettingTable.GLOBAL -> GLOBAL_URI
                SettingTable.SECURE -> SECURE_URI
            }

            val list = mutableListOf<SettingItem>()
            val seenKeys = mutableSetOf<String>()

            // 1. Try ContentResolver query (standard SetEdit cursor query)
            runCatching {
                cr.query(uri, arrayOf("name", "value"), null, null, "name ASC")?.use { cursor ->
                    val nameIdx = cursor.getColumnIndex("name")
                    val valIdx = cursor.getColumnIndex("value")
                    while (cursor.moveToNext()) {
                        val name = if (nameIdx != -1) cursor.getString(nameIdx) else null
                        val value = if (valIdx != -1) cursor.getString(valIdx) else null
                        if (!name.isNullOrEmpty() && seenKeys.add(name)) {
                            list.add(SettingItem(name, value.orEmpty(), table))
                        }
                    }
                }
            }

            // 2. Guarantee core keys are always populated even if raw table query is OEM-restricted
            val fallbackKeys = when (table) {
                SettingTable.SYSTEM -> listOf(
                    SystemProtectionHelper.MILLET_KEY,
                    SystemProtectionHelper.LEGACY_MILLET_KEY,
                    "screen_off_timeout",
                    "accelerometer_rotation",
                    "font_scale",
                    "sound_effects_enabled",
                    "vibrate_on",
                    "haptic_feedback_enabled",
                    "mode_ringer",
                    "system_locales",
                    "alarm_alert",
                    "notification_sound"
                )
                SettingTable.GLOBAL -> listOf(
                    "adb_enabled",
                    "adb_wifi_enabled",
                    "development_settings_enabled",
                    "wifi_on",
                    "bluetooth_on",
                    "mobile_data",
                    "airplane_mode_on",
                    "device_name",
                    "auto_time",
                    "auto_time_zone"
                )
                SettingTable.SECURE -> listOf(
                    "android_id",
                    "enabled_input_methods",
                    "default_input_method",
                    "location_mode",
                    "install_non_market_apps",
                    "accessibility_enabled"
                )
            }

            for (k in fallbackKeys) {
                if (!seenKeys.contains(k)) {
                    val value = runCatching {
                        when (table) {
                            SettingTable.SYSTEM -> Settings.System.getString(cr, k)
                            SettingTable.GLOBAL -> Settings.Global.getString(cr, k)
                            SettingTable.SECURE -> Settings.Secure.getString(cr, k)
                        }
                    }.getOrNull()
                    if (value != null && seenKeys.add(k)) {
                        list.add(SettingItem(k, value, table))
                    }
                }
            }

            // Always ensure MILLET_NO_RESTRICT_APP is present in System table
            if (table == SettingTable.SYSTEM && !seenKeys.contains(SystemProtectionHelper.MILLET_KEY)) {
                val current = SystemProtectionHelper.readMilletNoRestrict(context)
                list.add(SettingItem(SystemProtectionHelper.MILLET_KEY, current, SettingTable.SYSTEM))
            }

            list.sortedBy { it.name.lowercase() }
        }

    fun putSetting(context: Context, table: SettingTable, name: String, value: String): Boolean {
        if (name.isBlank()) return false
        val cr = context.contentResolver
        return when (table) {
            SettingTable.SYSTEM -> {
                runCatching {
                    Settings.System.putString(cr, name, value)
                }.getOrDefault(false)
            }
            SettingTable.GLOBAL -> {
                runCatching {
                    Settings.Global.putString(cr, name, value)
                }.getOrDefault(false)
            }
            SettingTable.SECURE -> {
                runCatching {
                    Settings.Secure.putString(cr, name, value)
                }.getOrDefault(false)
            }
        }
    }

    fun deleteSetting(context: Context, table: SettingTable, name: String): Boolean {
        if (name.isBlank()) return false
        val cr = context.contentResolver
        val uri = when (table) {
            SettingTable.SYSTEM -> SYSTEM_URI
            SettingTable.GLOBAL -> GLOBAL_URI
            SettingTable.SECURE -> SECURE_URI
        }
        val deletedFromCr = runCatching {
            cr.delete(uri, "name=?", arrayOf(name)) > 0
        }.getOrDefault(false)

        val setNullOk = runCatching {
            when (table) {
                SettingTable.SYSTEM -> Settings.System.putString(cr, name, "")
                SettingTable.GLOBAL -> Settings.Global.putString(cr, name, "")
                SettingTable.SECURE -> Settings.Secure.putString(cr, name, "")
            }
        }.getOrDefault(false)

        return deletedFromCr || setNullOk
    }
}
