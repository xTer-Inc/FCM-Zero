package com.example.ui

import android.app.Application
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.database.ContentObserver
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.PreferencesRepository
import com.example.data.UserPreferences
import com.example.service.FcmKeepAliveService
import com.example.setedit.SetEditRepository
import com.example.setedit.SettingItem
import com.example.setedit.SettingTable
import com.example.system.DeviceProtectionSnapshot
import com.example.system.GmsDiagnosticStatus
import com.example.system.InstalledAppInfo
import com.example.system.SystemProtectionHelper
import com.example.system.VietnamRegionDetector
import com.example.worker.ProtectionSyncWorker
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

enum class MainTab {
    Home, SetEdit, Device, Donate
}

data class HomeUiState(
    val apps: List<InstalledAppInfo> = emptyList(),
    val isLoadingApps: Boolean = true,
    val searchQuery: String = "",
    val showSystemApps: Boolean = false,
    val gmsStatus: GmsDiagnosticStatus = GmsDiagnosticStatus(
        gmsInstalled = true,
        gsfInstalled = true,
        locationProviderReady = true,
        findMyDeviceReady = true,
        gmsWhitelistedInMillet = true,
        totalWhitelistedCount = 0
    )
)

data class SetEditUiState(
    val selectedTable: SettingTable = SettingTable.SYSTEM,
    val settingsList: List<SettingItem> = emptyList(),
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val editingItem: SettingItem? = null,
    val isAddDialogOpen: Boolean = false,
    val writeSettingsGranted: Boolean = false,
    val writeSecureGranted: Boolean = false
)

class FcmZeroViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = PreferencesRepository(application)

    private val _isVietnamRegion = MutableStateFlow(VietnamRegionDetector.detectFastSync(application))
    val isVietnamRegion: StateFlow<Boolean> = _isVietnamRegion.asStateFlow()

    val preferences: StateFlow<UserPreferences> = prefsRepo.preferencesFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, UserPreferences())

    private fun currentStrings(): AppStrings = getAppStrings(resolveLanguage(preferences.value.appLanguage))

    private val _currentTab = MutableStateFlow(MainTab.Home)
    val currentTab: StateFlow<MainTab> = _currentTab.asStateFlow()

    private val _homeState = MutableStateFlow(HomeUiState())
    val homeState: StateFlow<HomeUiState> = _homeState.asStateFlow()

    private val _setEditState = MutableStateFlow(SetEditUiState())
    val setEditState: StateFlow<SetEditUiState> = _setEditState.asStateFlow()

    private val _protectionSnapshot = MutableStateFlow(
        DeviceProtectionSnapshot(
            fcmZeroWhitelisted = false,
            fcmZeroAutostartGranted = false,
            autostartCheckSupported = false,
            selfMaintenanceGranted = false,
            writeSettingsGranted = false,
            batteryOptimizationIgnored = false,
            automaticProtectionEnabled = false,
            requiredGmsItemsReady = false,
            persistentNotificationActive = FcmKeepAliveService.isRunning,
            rawMilletNoRestrict = ""
        )
    )
    val protectionSnapshot: StateFlow<DeviceProtectionSnapshot> = _protectionSnapshot.asStateFlow()

    private val _events = MutableSharedFlow<String>()
    val events: SharedFlow<String> = _events.asSharedFlow()

    private var milletObserver: ContentObserver? = null

    init {
        registerMilletContentObserver()
        autoMergeMilletIfPermitted()
        refreshSnapshot()
        loadInstalledApps()
        loadSettingsForCurrentTable()

        viewModelScope.launch {
            preferences.collect {
                refreshSnapshot()
            }
        }
    }

    override fun onCleared() {
        milletObserver?.let {
            runCatching {
                getApplication<Application>().contentResolver.unregisterContentObserver(it)
            }
        }
        milletObserver = null
        super.onCleared()
    }

    private fun registerMilletContentObserver() {
        val app = getApplication<Application>()
        val observer = object : ContentObserver(Handler(Looper.getMainLooper())) {
            override fun onChange(selfChange: Boolean, uri: Uri?) {
                super.onChange(selfChange, uri)
                refreshSnapshot()
                if (currentTab.value == MainTab.SetEdit) {
                    loadSettingsForCurrentTable()
                }
            }
        }
        milletObserver = observer
        runCatching {
            app.contentResolver.registerContentObserver(
                Settings.System.getUriFor(SystemProtectionHelper.MILLET_KEY),
                false,
                observer
            )
            app.contentResolver.registerContentObserver(
                Settings.System.getUriFor("system_locales"),
                false,
                observer
            )
        }
    }

    private fun autoMergeMilletIfPermitted() {
        viewModelScope.launch {
            val app = getApplication<Application>()
            val changed = withContext(Dispatchers.IO) {
                if (SystemProtectionHelper.canSelfMaintainWhitelist(app)) {
                    SystemProtectionHelper.enforceMilletWhitelistLocally(
                        app,
                        preferences.value.selectedPackages
                    )
                } else {
                    false
                }
            }
            if (changed) {
                refreshSnapshot()
            }
        }
    }

    fun onAppResumed() {
        autoMergeMilletIfPermitted()
        refreshSnapshot()
        _isVietnamRegion.value = VietnamRegionDetector.detectFastSync(getApplication())
        if (currentTab.value == MainTab.SetEdit) {
            loadSettingsForCurrentTable()
        }
    }

    fun selectTab(tab: MainTab) {
        _currentTab.value = tab
        if (tab == MainTab.SetEdit) {
            loadSettingsForCurrentTable()
        }
    }

    fun updateSearchQuery(query: String) {
        _homeState.update { it.copy(searchQuery = query) }
    }

    fun toggleShowSystemApps() {
        _homeState.update { it.copy(showSystemApps = !it.showSystemApps) }
    }

    private fun loadInstalledApps() {
        viewModelScope.launch {
            _homeState.update { it.copy(isLoadingApps = true) }
            val apps = SystemProtectionHelper.getInstalledLaunchableApps(getApplication())
            val gmsStatus = SystemProtectionHelper.checkGmsAndLocationStatus(getApplication())
            _homeState.update {
                it.copy(
                    apps = apps,
                    isLoadingApps = false,
                    gmsStatus = gmsStatus
                )
            }
        }
    }

    fun togglePackage(packageName: String) {
        viewModelScope.launch {
            val app = getApplication<Application>()
            val currentSelected = preferences.value.selectedPackages
            val (success, nextSelected) = SystemProtectionHelper.togglePackageInMillet(
                app,
                packageName,
                currentSelected
            )
            prefsRepo.setSelectedPackages(nextSelected)
            refreshSnapshot()
            val msg = if (success) {
                currentStrings().instantMilletUpdatedToast
            } else {
                currentStrings().heroNeedsAttentionDesc
            }
            _events.emit(msg)
        }
    }

    fun launchFcmDiagnostics() {
        val app = getApplication<Application>()
        val success = SystemProtectionHelper.launchFcmDiagnostics(app)
        viewModelScope.launch {
            if (success) {
                _events.emit(currentStrings().fcmWakeSentToast)
            } else {
                _events.emit(currentStrings().fcmDiagnosticsMissingToast)
            }
        }
    }

    fun openGmsBatterySettings() {
        SystemProtectionHelper.openGmsBatteryAndLocationSettings(getApplication())
    }

    fun openAppDetails(packageName: String) {
        SystemProtectionHelper.openAppDetailsSettings(getApplication(), packageName)
    }

    // --- SetEdit Tab Methods ---

    fun selectSetEditTable(table: SettingTable) {
        _setEditState.update { it.copy(selectedTable = table) }
        loadSettingsForCurrentTable()
    }

    fun updateSetEditSearch(query: String) {
        _setEditState.update { it.copy(searchQuery = query) }
    }

    fun openEditSettingDialog(item: SettingItem) {
        _setEditState.update { it.copy(editingItem = item) }
    }

    fun closeEditSettingDialog() {
        _setEditState.update { it.copy(editingItem = null) }
    }

    fun openAddSettingDialog() {
        _setEditState.update { it.copy(isAddDialogOpen = true) }
    }

    fun closeAddSettingDialog() {
        _setEditState.update { it.copy(isAddDialogOpen = false) }
    }

    fun saveSetting(table: SettingTable, name: String, value: String) {
        viewModelScope.launch {
            val app = getApplication<Application>()
            val ok = SetEditRepository.putSetting(app, table, name, value)
            if (ok) {
                _events.emit(currentStrings().setEditWriteSuccess)
                loadSettingsForCurrentTable()
                refreshSnapshot()
            } else {
                _events.emit(currentStrings().setEditWriteFailed)
            }
            closeEditSettingDialog()
            closeAddSettingDialog()
        }
    }

    fun deleteSetting(table: SettingTable, name: String) {
        viewModelScope.launch {
            val app = getApplication<Application>()
            val ok = SetEditRepository.deleteSetting(app, table, name)
            if (ok) {
                _events.emit(currentStrings().setEditWriteSuccess)
                loadSettingsForCurrentTable()
                refreshSnapshot()
            } else {
                _events.emit(currentStrings().setEditWriteFailed)
            }
            closeEditSettingDialog()
        }
    }

    fun loadSettingsForCurrentTable() {
        viewModelScope.launch {
            _setEditState.update { it.copy(isLoading = true) }
            val app = getApplication<Application>()
            val table = _setEditState.value.selectedTable
            val list = SetEditRepository.loadSettings(app, table)
            val writeSettings = SystemProtectionHelper.hasWriteSettings(app)
            val writeSecure = SystemProtectionHelper.hasWriteSecureSettings(app)
            _setEditState.update {
                it.copy(
                    settingsList = list,
                    isLoading = false,
                    writeSettingsGranted = writeSettings,
                    writeSecureGranted = writeSecure
                )
            }
        }
    }

    // --- System / Protection Methods ---

    fun refreshSnapshot() {
        val app = getApplication<Application>()
        val snapshot = SystemProtectionHelper.getProtectionSnapshot(
            context = app,
            autoProtectionEnabled = preferences.value.autoProtectionEnabled,
            persistentNotificationActive = FcmKeepAliveService.isRunning
        )
        _protectionSnapshot.value = snapshot
        val gmsStatus = SystemProtectionHelper.checkGmsAndLocationStatus(app)
        _homeState.update { it.copy(gmsStatus = gmsStatus) }
    }

    fun toggleAutoProtection(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setAutoProtectionEnabled(enabled)
            val app = getApplication<Application>()
            if (enabled) {
                SystemProtectionHelper.enforceMilletWhitelistLocally(
                    app,
                    preferences.value.selectedPackages
                )
                ProtectionSyncWorker.schedule(app)
            } else {
                ProtectionSyncWorker.cancel(app)
            }
            refreshSnapshot()
        }
    }

    fun togglePersistentNotification(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setPersistentNotificationEnabled(enabled)
            val app = getApplication<Application>()
            if (enabled) {
                FcmKeepAliveService.start(app)
            } else {
                FcmKeepAliveService.stop(app)
            }
            refreshSnapshot()
        }
    }

    fun setLanguage(languageCode: String) {
        viewModelScope.launch {
            prefsRepo.setAppLanguage(languageCode)
        }
    }

    fun openManageWriteSettings() {
        SystemProtectionHelper.openManageWriteSettings(getApplication())
    }

    fun requestIgnoreBatteryOptimizations() {
        SystemProtectionHelper.requestIgnoreBatteryOptimizations(getApplication())
    }

    fun copyMilletWhitelistToClipboard() {
        val app = getApplication<Application>()
        val raw = SystemProtectionHelper.readMilletNoRestrict(app)
        val cm = app.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        cm.setPrimaryClip(ClipData.newPlainText("MILLET_NO_RESTRICT_APP", raw))
        viewModelScope.launch {
            _events.emit(currentStrings().copiedWhitelistToast)
        }
    }

    fun enforceProtectionNow() {
        viewModelScope.launch {
            val app = getApplication<Application>()
            val ok = SystemProtectionHelper.enforceMilletWhitelistLocally(
                app,
                preferences.value.selectedPackages
            )
            SystemProtectionHelper.wakeFcmNow(app)
            refreshSnapshot()
            val msg = if (ok) {
                currentStrings().protectNowSuccessToast
            } else {
                currentStrings().heroNeedsAttentionDesc
            }
            _events.emit(msg)
        }
    }

    fun saveDonateQrToGallery() {
        val app = getApplication<Application>()
        val ok = com.example.ui.screens.saveQrBitmapToGallery(app)
        viewModelScope.launch {
            if (ok) {
                _events.emit(currentStrings().qrSavedSuccess("Pictures/"))
            } else {
                _events.emit(currentStrings().qrSavedError)
            }
        }
    }

    fun emitToastMessage(msg: String) {
        viewModelScope.launch {
            _events.emit(msg)
        }
    }

    fun toggleTheme() {
        viewModelScope.launch {
            prefsRepo.setIsDarkTheme(!preferences.value.isDarkTheme)
        }
    }

    fun setAppLanguage(lang: AppLanguage) {
        viewModelScope.launch {
            prefsRepo.setAppLanguage(lang.code)
        }
    }
}
