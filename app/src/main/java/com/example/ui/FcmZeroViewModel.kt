package com.example.ui

import android.app.Application
import android.database.ContentObserver
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import android.content.pm.PackageManager
import com.example.adb.AdbDiscoveryCoordinator
import com.example.adb.AdbPairingClient
import com.example.adb.AdbTlsClient
import com.example.adb.FixExecutionSummary
import com.example.adb.FixStepProgress
import com.example.adb.NsdDiscoveryState
import com.example.adb.ShizukuFixExecutor
import com.example.adb.ShizukuStatus
import com.example.data.PreferencesRepository
import com.example.data.UserPreferences
import com.example.service.AdbPairingNotificationService
import com.example.service.FcmKeepAliveService
import com.example.system.DeviceProtectionSnapshot
import com.example.system.InstalledAppInfo
import com.example.system.SystemProtectionHelper
import com.example.system.VietnamRegionDetector
import com.example.worker.ProtectionSyncWorker
import kotlinx.coroutines.flow.first
import rikka.shizuku.Shizuku
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class MainTab {
    Home, Device, Donate
}

enum class AdbConnectionBadge {
    ReadyPaired,
    DisconnectedSafeForBanking,
    TapToPair
}

data class HomeUiState(
    val apps: List<InstalledAppInfo> = emptyList(),
    val isLoadingApps: Boolean = true,
    val searchQuery: String = "",
    val showSystemApps: Boolean = false,
    val isPairingSheetOpen: Boolean = false,
    val manualHost: String = "127.0.0.1",
    val manualPairingPort: String = "",
    val manualConnectPort: String = "",
    val pairingCode: String = "",
    val isPairingInProgress: Boolean = false,
    val pairingError: String? = null,
    val fixProgress: FixStepProgress? = null,
    val fixSummaryDialog: FixExecutionSummary? = null
)

class FcmZeroViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = PreferencesRepository(application)
    private val nsdDiscovery = AdbDiscoveryCoordinator.getOrCreate(application)
    private val pairingClient = AdbPairingClient(application)
    private val adbClient = AdbTlsClient(application)
    private val shizukuExecutor = ShizukuFixExecutor(application)

    private val _isVietnamRegion = MutableStateFlow(VietnamRegionDetector.detectFastSync(application))
    val isVietnamRegion: StateFlow<Boolean> = _isVietnamRegion.asStateFlow()

    val preferences: StateFlow<UserPreferences> = prefsRepo.preferencesFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, UserPreferences())

    private fun currentStrings(): AppStrings = getAppStrings(resolveLanguage(preferences.value.appLanguage))
    private fun stringsFor(prefs: UserPreferences): AppStrings = getAppStrings(resolveLanguage(prefs.appLanguage))

    val nsdState: StateFlow<NsdDiscoveryState> = nsdDiscovery.state

    private val _shizukuStatus = MutableStateFlow(ShizukuStatus())
    val shizukuStatus: StateFlow<ShizukuStatus> = _shizukuStatus.asStateFlow()

    private val _shouldRequestStartupXiaomiPermissions = MutableStateFlow(false)
    val shouldRequestStartupXiaomiPermissions: StateFlow<Boolean> =
        _shouldRequestStartupXiaomiPermissions.asStateFlow()

    private val _currentTab = MutableStateFlow(MainTab.Home)
    val currentTab: StateFlow<MainTab> = _currentTab.asStateFlow()

    private val _homeState = MutableStateFlow(HomeUiState())
    val homeState: StateFlow<HomeUiState> = _homeState.asStateFlow()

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
            wirelessAdbCurrentlyOn = false,
            rawMilletNoRestrict = ""
        )
    )
    val protectionSnapshot: StateFlow<DeviceProtectionSnapshot> = _protectionSnapshot.asStateFlow()

    private val _events = MutableSharedFlow<String>()
    val events: SharedFlow<String> = _events.asSharedFlow()

    val adbBadge: StateFlow<AdbConnectionBadge> = combine(
        preferences,
        nsdState,
        protectionSnapshot
    ) { prefs, nsd, snap ->
        when {
            nsd.connectEndpoint != null && (prefs.isPaired || snap.wirelessAdbCurrentlyOn) ->
                AdbConnectionBadge.ReadyPaired
            !snap.wirelessAdbCurrentlyOn && (prefs.isPaired || snap.selfMaintenanceGranted) ->
                AdbConnectionBadge.DisconnectedSafeForBanking
            else -> AdbConnectionBadge.TapToPair
        }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, AdbConnectionBadge.TapToPair)

    private val milletObserver = object : ContentObserver(Handler(Looper.getMainLooper())) {
        override fun onChange(selfChange: Boolean) {
            viewModelScope.launch(Dispatchers.IO) {
                val ctx = getApplication<Application>()
                val prefs = preferences.value
                val readyForAutoMaintain = SystemProtectionHelper.isBatteryOptimizationIgnored(ctx) &&
                    SystemProtectionHelper.hasWriteSettings(ctx)
                if (prefs.autoProtectionEnabled || readyForAutoMaintain) {
                    SystemProtectionHelper.enforceMilletWhitelistLocally(ctx, prefs.selectedPackages)
                }
                refreshSnapshot()
            }
        }
    }

    private val shizukuBinderReceivedListener = Shizuku.OnBinderReceivedListener {
        refreshShizukuStatus()
    }

    private val shizukuBinderDeadListener = Shizuku.OnBinderDeadListener {
        refreshShizukuStatus()
    }

    private val shizukuPermissionListener = Shizuku.OnRequestPermissionResultListener { requestCode, grantResult ->
        if (requestCode == ShizukuFixExecutor.REQUEST_CODE_SHIZUKU) {
            refreshShizukuStatus()
            if (grantResult == PackageManager.PERMISSION_GRANTED) {
                executeShizukuBatchFix()
            } else {
                viewModelScope.launch {
                    val strings = currentStrings()
                    _events.emit(strings.shizukuPermissionDeniedToast)
                }
            }
        }
    }

    init {
        loadInstalledApps()

        runCatching {
            Shizuku.addBinderReceivedListenerSticky(shizukuBinderReceivedListener)
            Shizuku.addBinderDeadListener(shizukuBinderDeadListener)
            Shizuku.addRequestPermissionResultListener(shizukuPermissionListener)
        }

        viewModelScope.launch(Dispatchers.IO) {
            _isVietnamRegion.value = VietnamRegionDetector.detectFullAsync(application)
            delay(250)
            nsdDiscovery.startDiscovery()
            _shizukuStatus.value = shizukuExecutor.getStatus()
            runCatching {
                application.contentResolver.registerContentObserver(
                    Settings.System.getUriFor(SystemProtectionHelper.MILLET_KEY),
                    false,
                    milletObserver
                )
                application.contentResolver.registerContentObserver(
                    Settings.Global.getUriFor(SystemProtectionHelper.LEGACY_MILLET_KEY),
                    false,
                    milletObserver
                )
                application.contentResolver.registerContentObserver(
                    Settings.System.getUriFor(SystemProtectionHelper.LEGACY_MILLET_KEY),
                    false,
                    milletObserver
                )
                application.contentResolver.registerContentObserver(
                    Settings.Global.getUriFor("adb_wifi_enabled"),
                    false,
                    milletObserver
                )
            }
            onAppResumed()
        }

        viewModelScope.launch {
            nsdDiscovery.state.collect { nsd ->
                AdbDiscoveryCoordinator.updateStateSnapshot(nsd)
                _homeState.update { state ->
                    var updated = state
                    nsd.pairingEndpoint?.let { ep ->
                        updated = updated.copy(
                            manualHost = ep.host,
                            manualPairingPort = ep.port.toString()
                        )
                    }
                    nsd.connectEndpoint?.let { ep ->
                        updated = updated.copy(
                            manualHost = ep.host,
                            manualConnectPort = ep.port.toString()
                        )
                    }
                    updated
                }
            }
        }

        viewModelScope.launch {
            val initialPrefs = prefsRepo.preferencesFlow.first()
            if (!initialPrefs.xiaomiPromptCompleted) {
                _shouldRequestStartupXiaomiPermissions.value = true
            }
        }

        viewModelScope.launch {
            AdbDiscoveryCoordinator.pendingFixSummary.collect { summary ->
                if (summary != null) {
                    _homeState.update {
                        it.copy(
                            fixProgress = null,
                            fixSummaryDialog = summary
                        )
                    }
                    AdbDiscoveryCoordinator.consumeFixSummary()
                    refreshSnapshot()
                }
            }
        }

        viewModelScope.launch {
            preferences.collect {
                refreshSnapshot()
            }
        }
    }

    fun selectTab(tab: MainTab) {
        if (tab == MainTab.Donate && !isVietnamRegion.value && !preferences.value.previewDonateTab) return
        _currentTab.value = tab
        if (tab == MainTab.Device) {
            refreshSnapshot()
        }
    }

    fun setAppLanguage(language: AppLanguage) {
        viewModelScope.launch {
            prefsRepo.setAppLanguage(language.code)
        }
    }

    fun toggleLanguage() {
        viewModelScope.launch {
            val current = resolveLanguage(preferences.value.appLanguage)
            val next = when (current) {
                AppLanguage.VI -> AppLanguage.EN
                AppLanguage.EN -> AppLanguage.ZH
                AppLanguage.ZH -> AppLanguage.JA
                AppLanguage.JA -> AppLanguage.KO
                AppLanguage.KO -> AppLanguage.ES
                AppLanguage.ES -> AppLanguage.FR
                AppLanguage.FR -> AppLanguage.RU
                AppLanguage.RU -> AppLanguage.VI
            }
            prefsRepo.setAppLanguage(next.code)
        }
    }

    fun toggleTheme() {
        viewModelScope.launch {
            prefsRepo.setDarkTheme(!preferences.value.isDarkTheme)
        }
    }

    fun runFixForSelectedApps() {
        val ctx = getApplication<Application>()
        val selected = preferences.value.selectedPackages
        if (selected.isEmpty()) return

        val hasAdbOrShizuku = nsdState.value.connectEndpoint != null ||
            preferences.value.isPaired ||
            shizukuExecutor.getStatus().isServiceRunning

        viewModelScope.launch {
            // Always update MILLET_NO_RESTRICT_APP locally first
            SystemProtectionHelper.enforceMilletWhitelistLocally(ctx, selected)
            if (!preferences.value.autoProtectionEnabled) {
                prefsRepo.setAutoProtection(true)
                ProtectionSyncWorker.schedule(ctx)
            }

            if (hasAdbOrShizuku) {
                if (nsdState.value.connectEndpoint != null) {
                    runAutoFullFix()
                } else {
                    runFullFixViaShizuku()
                }
            } else {
                // Fallback: open App Info / Battery Saver / MIUI Perm Editor for each selected app
                var launchedCount = 0
                selected.forEach { pkg ->
                    val opened = runCatching {
                        val intent = android.content.Intent(
                            android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                            android.net.Uri.parse("package:$pkg")
                        ).apply {
                            addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
                        }
                        ctx.startActivity(intent)
                        true
                    }.getOrDefault(false)
                    if (opened) launchedCount++
                }
                val strings = getAppStrings(resolveLanguage(preferences.value.appLanguage))
                _events.emit("Đã mở cài đặt cho $launchedCount ứng dụng để cấp quyền thủ công!")
            }
        }
    }

    fun loadInstalledApps() {
        viewModelScope.launch {
            _homeState.update { it.copy(isLoadingApps = true) }
            val apps = SystemProtectionHelper.getInstalledLaunchableApps(getApplication())
            _homeState.update { it.copy(apps = apps, isLoadingApps = false) }
        }
    }

    fun updateSearchQuery(query: String) {
        _homeState.update { it.copy(searchQuery = query) }
    }

    fun toggleShowSystemApps() {
        _homeState.update { it.copy(showSystemApps = !it.showSystemApps) }
    }

    fun togglePackageSelection(packageName: String) {
        viewModelScope.launch {
            val current = preferences.value.selectedPackages.toMutableSet()
            if (!current.add(packageName)) {
                current.remove(packageName)
            }
            prefsRepo.setSelectedPackages(current)
        }
    }

    fun openPairingSheet() {
        nsdDiscovery.startDiscovery()
        _homeState.update { it.copy(isPairingSheetOpen = true, pairingError = null) }
    }

    fun closePairingSheet() {
        _homeState.update { it.copy(isPairingSheetOpen = false, pairingError = null) }
    }

    fun updateManualHost(host: String) {
        _homeState.update { it.copy(manualHost = host) }
    }

    fun updateManualPairingPort(port: String) {
        _homeState.update { it.copy(manualPairingPort = port.filter { ch -> ch.isDigit() }) }
    }

    fun updateManualConnectPort(port: String) {
        _homeState.update { it.copy(manualConnectPort = port.filter { ch -> ch.isDigit() }) }
    }

    fun updatePairingCode(code: String) {
        _homeState.update { it.copy(pairingCode = code.filter { ch -> ch.isDigit() }.take(6)) }
    }

    fun pairWirelessAdb() {
        val state = _homeState.value
        val host = state.manualHost.trim().ifEmpty {
            nsdState.value.pairingEndpoint?.host ?: "127.0.0.1"
        }
        val port = state.manualPairingPort.toIntOrNull()
            ?: nsdState.value.pairingEndpoint?.port
        val code = state.pairingCode.trim()

        if (port == null || port <= 0) {
            _homeState.update { it.copy(pairingError = "Enter or wait for mDNS pairing port") }
            return
        }
        if (code.length != 6) {
            _homeState.update { it.copy(pairingError = "Enter 6-digit pairing code") }
            return
        }

        viewModelScope.launch {
            _homeState.update { it.copy(isPairingInProgress = true, pairingError = null) }
            val result = pairingClient.pair(host, port, code)
            result.onSuccess {
                prefsRepo.setPaired(true)
                val strings = currentStrings()
                _homeState.update {
                    it.copy(
                        isPairingInProgress = false,
                        isPairingSheetOpen = false,
                        pairingCode = ""
                    )
                }
                _events.emit(strings.pairingSuccessMsg)
                refreshSnapshot()
            }.onFailure { err ->
                _homeState.update {
                    it.copy(
                        isPairingInProgress = false,
                        pairingError = err.message ?: "Pairing failed"
                    )
                }
            }
        }
    }

    fun runAutoFullFix() {
        val connectEndpoint = nsdState.value.connectEndpoint
        val host = _homeState.value.manualHost.trim().ifEmpty { connectEndpoint?.host ?: "127.0.0.1" }
        val port = _homeState.value.manualConnectPort.toIntOrNull() ?: connectEndpoint?.port

        if (port == null || port <= 0) {
            openPairingSheet()
            return
        }

        val selected = preferences.value.selectedPackages.toList()
        viewModelScope.launch {
            val summary = adbClient.applyFullFixAndSecureDevice(
                host = host,
                port = port,
                selectedPackages = selected,
                onProgress = { progress ->
                    _homeState.update { it.copy(fixProgress = progress) }
                }
            )
            if (summary.writeSecureSettingsGranted) {
                prefsRepo.setAutoProtection(true)
                ProtectionSyncWorker.schedule(getApplication())
            }
            _homeState.update {
                it.copy(
                    fixProgress = null,
                    fixSummaryDialog = summary
                )
            }
            refreshSnapshot()
        }
    }

    fun runFullFixViaShizuku() {
        val status = shizukuExecutor.getStatus()
        _shizukuStatus.value = status
        if (!status.isServiceRunning) {
            viewModelScope.launch {
                val strings = currentStrings()
                _events.emit(strings.shizukuNotRunningToast)
            }
            return
        }
        if (!status.isPermissionGranted) {
            val requested = shizukuExecutor.requestPermission()
            if (!requested) {
                viewModelScope.launch {
                    val strings = currentStrings()
                    _events.emit(strings.shizukuNotRunningToast)
                }
            }
            return
        }
        executeShizukuBatchFix()
    }

    private fun executeShizukuBatchFix() {
        if (_homeState.value.fixProgress != null) return
        val selected = preferences.value.selectedPackages.toList()
        viewModelScope.launch {
            val summary = shizukuExecutor.applyFullFixViaShizuku(
                selectedPackages = selected,
                onProgress = { progress ->
                    _homeState.update { it.copy(fixProgress = progress) }
                }
            )
            if (summary.writeSecureSettingsGranted) {
                prefsRepo.setAutoProtection(true)
                ProtectionSyncWorker.schedule(getApplication())
            }
            _homeState.update {
                it.copy(
                    fixProgress = null,
                    fixSummaryDialog = summary
                )
            }
            refreshSnapshot()
        }
    }

    fun dismissSecurityDialog() {
        _homeState.update { it.copy(fixSummaryDialog = null) }
        refreshSnapshot()
    }

    fun refreshShizukuStatus() {
        viewModelScope.launch(Dispatchers.IO) {
            _shizukuStatus.value = shizukuExecutor.getStatus()
        }
    }

    fun refreshSnapshot() {
        viewModelScope.launch(Dispatchers.IO) {
            _shizukuStatus.value = shizukuExecutor.getStatus()
            val prefs = preferences.value
            _protectionSnapshot.value = SystemProtectionHelper.getProtectionSnapshot(
                context = getApplication(),
                autoProtectionEnabled = prefs.autoProtectionEnabled,
                persistentNotificationActive = FcmKeepAliveService.isRunning || prefs.persistentNotificationEnabled
            )
        }
    }

    fun protectNowFromDeviceTab() {
        val ctx = getApplication<Application>()
        if (SystemProtectionHelper.canSelfMaintainWhitelist(ctx)) {
            viewModelScope.launch {
                val updated = SystemProtectionHelper.enforceMilletWhitelistLocally(
                    ctx,
                    preferences.value.selectedPackages
                )
                prefsRepo.setAutoProtection(true)
                ProtectionSyncWorker.schedule(ctx)
                if (!SystemProtectionHelper.isBatteryOptimizationIgnored(ctx)) {
                    SystemProtectionHelper.requestIgnoreBatteryOptimizations(ctx)
                }
                refreshSnapshot()
                if (updated) {
                    val strings = currentStrings()
                    _events.emit(strings.protectNowSuccessToast)
                }
            }
        } else {
            SystemProtectionHelper.openManageWriteSettings(ctx)
        }
    }

    fun setAutoProtectionEnabled(enabled: Boolean) {
        viewModelScope.launch {
            val ctx = getApplication<Application>()
            prefsRepo.setAutoProtection(enabled)
            if (enabled) {
                SystemProtectionHelper.enforceMilletWhitelistLocally(
                    ctx,
                    preferences.value.selectedPackages
                )
                ProtectionSyncWorker.schedule(ctx)
            } else {
                ProtectionSyncWorker.cancel(ctx)
            }
            refreshSnapshot()
        }
    }

    fun setPersistentNotificationEnabled(enabled: Boolean) {
        viewModelScope.launch {
            val ctx = getApplication<Application>()
            prefsRepo.setPersistentNotification(enabled)
            if (enabled) {
                FcmKeepAliveService.start(ctx)
            } else {
                FcmKeepAliveService.stop(ctx)
            }
            refreshSnapshot()
        }
    }

    fun onAppResumed() {
        viewModelScope.launch(Dispatchers.IO) {
            val ctx = getApplication<Application>()
            val prefs = preferences.value
            val batteryIgnored = SystemProtectionHelper.isBatteryOptimizationIgnored(ctx)
            val writeSettingsGranted = SystemProtectionHelper.hasWriteSettings(ctx)

            if (!_isVietnamRegion.value) {
                val detected = VietnamRegionDetector.detectFullAsync(ctx)
                if (detected) _isVietnamRegion.value = true
            }

            if (batteryIgnored && writeSettingsGranted) {
                val beforeEntries = SystemProtectionHelper.parseMilletPackages(
                    SystemProtectionHelper.readMilletNoRestrict(ctx)
                ).toSet()
                val hadRequiredBefore = beforeEntries.contains(SystemProtectionHelper.APP_PACKAGE) &&
                    beforeEntries.contains(SystemProtectionHelper.GMS_PACKAGE) &&
                    beforeEntries.contains(SystemProtectionHelper.VENDING_PACKAGE) &&
                    prefs.selectedPackages.all { beforeEntries.contains(it) }

                val wroteOk = SystemProtectionHelper.enforceMilletWhitelistLocally(
                    ctx,
                    prefs.selectedPackages
                )
                if (!prefs.autoProtectionEnabled) {
                    prefsRepo.setAutoProtection(true)
                    ProtectionSyncWorker.schedule(ctx)
                }
                if (wroteOk && (!hadRequiredBefore || !prefs.autoProtectionEnabled)) {
                    val strings = stringsFor(prefs)
                    _events.emit(strings.autoOverwriteMilletSuccessToast)
                }
            }
            refreshSnapshot()
        }
    }

    fun requestUnrestrictedBackground() {
        SystemProtectionHelper.requestIgnoreBatteryOptimizations(getApplication())
    }

    fun requestWriteSettingsAndXiaomiPermissions() {
        val ctx = getApplication<Application>()
        if (!SystemProtectionHelper.hasWriteSettings(ctx)) {
            SystemProtectionHelper.openManageWriteSettings(ctx)
        } else {
            openXiaomiFullPermissions(fallbackAllowed = true)
        }
    }

    fun openXiaomiAppPermEditor() {
        openXiaomiFullPermissions(fallbackAllowed = true)
    }

    fun emitToastMessage(message: String) {
        viewModelScope.launch {
            _events.emit(message)
        }
    }

    fun setPreviewDonateTab(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setPreviewDonateTab(enabled)
            if (!enabled && !isVietnamRegion.value && _currentTab.value == MainTab.Donate) {
                _currentTab.value = MainTab.Device
            }
        }
    }

    fun wakeFcmNow() {
        viewModelScope.launch {
            SystemProtectionHelper.wakeFcmNow(getApplication())
            val strings = currentStrings()
            _events.emit(strings.fcmWakeSentToast)
        }
    }

    fun openFcmDiagnostics() {
        val opened = SystemProtectionHelper.openFcmDiagnostics(getApplication())
        if (!opened) {
            viewModelScope.launch {
                val strings = currentStrings()
                _events.emit(strings.fcmDiagnosticsMissingToast)
            }
        }
    }

    fun openMiuiAutostart() {
        SystemProtectionHelper.openMiuiAutostartSettings(getApplication())
    }

    fun consumeStartupXiaomiPermissionPrompt() {
        _shouldRequestStartupXiaomiPermissions.value = false
        viewModelScope.launch {
            prefsRepo.setXiaomiPromptCompleted(true)
        }
    }

    fun openXiaomiFullPermissions(fallbackAllowed: Boolean) {
        val ctx = getApplication<Application>()
        val openedMiui = SystemProtectionHelper.openXiaomiPermissionsEditor(
            context = ctx,
            allowFallbackToAppDetails = fallbackAllowed
        )
        if (openedMiui && fallbackAllowed) {
            viewModelScope.launch {
                val strings = currentStrings()
                _events.emit(strings.xiaomiPermissionsOpenedToast)
            }
        }
        refreshSnapshot()
    }

    fun openDeveloperSettings() {
        SystemProtectionHelper.openDeveloperSettings(getApplication())
    }

    fun startNotificationPairingAndOpenDevSettings() {
        val ctx = getApplication<Application>()
        AdbPairingNotificationService.start(ctx)
        _homeState.update { it.copy(isPairingSheetOpen = false) }
        SystemProtectionHelper.openDeveloperSettings(ctx)
        viewModelScope.launch {
            val strings = currentStrings()
            _events.emit(strings.notificationPairingStartedToast)
        }
    }

    fun saveDonateQrToGallery() {
        viewModelScope.launch {
            val strings = currentStrings()
            SystemProtectionHelper.saveQrToGallery(getApplication())
                .onSuccess { path ->
                    _events.emit(strings.qrSavedSuccess(path))
                }
                .onFailure {
                    _events.emit(strings.qrSavedError)
                }
        }
    }

    override fun onCleared() {
        runCatching {
            Shizuku.removeBinderReceivedListener(shizukuBinderReceivedListener)
            Shizuku.removeBinderDeadListener(shizukuBinderDeadListener)
            Shizuku.removeRequestPermissionResultListener(shizukuPermissionListener)
        }
        if (!AdbPairingNotificationService.isRunning) {
            nsdDiscovery.stopDiscovery()
        }
        runCatching {
            getApplication<Application>().contentResolver.unregisterContentObserver(milletObserver)
        }
        super.onCleared()
    }
}
