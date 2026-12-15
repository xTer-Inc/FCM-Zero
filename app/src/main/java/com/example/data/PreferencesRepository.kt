package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Locale

private val Context.dataStore by preferencesDataStore(name = "fcm_zero_prefs")

data class UserPreferences(
    val appLanguage: String = "",
    val isVietnamese: Boolean = false,
    val isDarkTheme: Boolean = true,
    val selectedPackages: Set<String> = emptySet(),
    val autoProtectionEnabled: Boolean = false,
    val persistentNotificationEnabled: Boolean = false,
    val isPaired: Boolean = false,
    val previewDonateTab: Boolean = false,
    val xiaomiPromptCompleted: Boolean = false
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val APP_LANGUAGE = stringPreferencesKey("app_language")
        val IS_VIETNAMESE = booleanPreferencesKey("is_vietnamese")
        val IS_DARK_THEME = booleanPreferencesKey("is_dark_theme")
        val SELECTED_PACKAGES = stringSetPreferencesKey("selected_packages")
        val AUTO_PROTECTION = booleanPreferencesKey("auto_protection")
        val PERSISTENT_NOTIFICATION = booleanPreferencesKey("persistent_notification")
        val IS_PAIRED = booleanPreferencesKey("is_paired")
        val PREVIEW_DONATE_TAB = booleanPreferencesKey("preview_donate_tab")
        val XIAOMI_PROMPT_COMPLETED = booleanPreferencesKey("xiaomi_prompt_completed")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        val lang = prefs[Keys.APP_LANGUAGE] ?: ""
        UserPreferences(
            appLanguage = lang,
            isVietnamese = lang.equals("vi", ignoreCase = true) || (lang.isEmpty() && Locale.getDefault().language.equals("vi", ignoreCase = true)),
            isDarkTheme = prefs[Keys.IS_DARK_THEME] ?: true,
            selectedPackages = prefs[Keys.SELECTED_PACKAGES] ?: emptySet(),
            autoProtectionEnabled = prefs[Keys.AUTO_PROTECTION] ?: false,
            persistentNotificationEnabled = prefs[Keys.PERSISTENT_NOTIFICATION] ?: false,
            isPaired = prefs[Keys.IS_PAIRED] ?: false,
            previewDonateTab = prefs[Keys.PREVIEW_DONATE_TAB] ?: false,
            xiaomiPromptCompleted = prefs[Keys.XIAOMI_PROMPT_COMPLETED] ?: false
        )
    }

    suspend fun setAppLanguage(code: String) {
        context.dataStore.edit {
            it[Keys.APP_LANGUAGE] = code
            it[Keys.IS_VIETNAMESE] = code.equals("vi", ignoreCase = true)
        }
    }

    suspend fun setDarkTheme(isDark: Boolean) {
        context.dataStore.edit { it[Keys.IS_DARK_THEME] = isDark }
    }

    suspend fun setSelectedPackages(packages: Set<String>) {
        context.dataStore.edit { it[Keys.SELECTED_PACKAGES] = packages }
    }

    suspend fun setAutoProtection(enabled: Boolean) {
        context.dataStore.edit { it[Keys.AUTO_PROTECTION] = enabled }
    }

    suspend fun setAutoProtectionEnabled(enabled: Boolean) = setAutoProtection(enabled)

    suspend fun setPersistentNotification(enabled: Boolean) {
        context.dataStore.edit { it[Keys.PERSISTENT_NOTIFICATION] = enabled }
    }

    suspend fun setPersistentNotificationEnabled(enabled: Boolean) = setPersistentNotification(enabled)

    suspend fun setIsDarkTheme(isDark: Boolean) = setDarkTheme(isDark)

    suspend fun setPaired(paired: Boolean) {
        context.dataStore.edit { it[Keys.IS_PAIRED] = paired }
    }

    suspend fun setPreviewDonateTab(enabled: Boolean) {
        context.dataStore.edit { it[Keys.PREVIEW_DONATE_TAB] = enabled }
    }

    suspend fun setXiaomiPromptCompleted(completed: Boolean) {
        context.dataStore.edit { it[Keys.XIAOMI_PROMPT_COMPLETED] = completed }
    }
}
