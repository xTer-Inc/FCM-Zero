package com.example

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.system.SystemProtectionHelper
import com.example.ui.FcmZeroViewModel
import com.example.ui.MainTab
import com.example.ui.components.LanguagePickerDialog
import com.example.ui.components.LiquidGlassBottomBar
import com.example.ui.components.LiquidGlassTopBar
import com.example.ui.components.LiquidMeshBackground
import com.example.ui.resolveLanguage
import com.example.ui.getAppStrings
import com.example.ui.screens.DeviceScreen
import com.example.ui.screens.DonateScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.FCMZeroTheme

class MainActivity : ComponentActivity() {

    companion object {
        const val REQUEST_CODE_XIAOMI_PERMS = 1001
    }

    private val viewModel: FcmZeroViewModel by viewModels()
    private var pendingManualXiaomiEditor: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FcmZeroApp(
                viewModel = viewModel,
                onRequestXiaomiPermissions = { manual ->
                    requestXiaomiBatchPermissions(manual)
                }
            )
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.onAppResumed()
    }

    fun requestXiaomiBatchPermissions(manual: Boolean) {
        pendingManualXiaomiEditor = manual
        ActivityCompat.requestPermissions(
            this,
            SystemProtectionHelper.getStartupRuntimePermissions(),
            REQUEST_CODE_XIAOMI_PERMS
        )
    }

    @Deprecated("Deprecated in Java")
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        @Suppress("DEPRECATION")
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_CODE_XIAOMI_PERMS) {
            val manual = pendingManualXiaomiEditor
            pendingManualXiaomiEditor = false
            if (manual) {
                if (!Settings.System.canWrite(this)) {
                    SystemProtectionHelper.openManageWriteSettings(this)
                } else if (SystemProtectionHelper.hasAppPermEditor(this)) {
                    viewModel.openXiaomiFullPermissions(fallbackAllowed = true)
                }
            }
            viewModel.onAppResumed()
        }
    }
}

@Composable
fun FcmZeroApp(
    viewModel: FcmZeroViewModel,
    onRequestXiaomiPermissions: (Boolean) -> Unit
) {
    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val homeState by viewModel.homeState.collectAsStateWithLifecycle()
    val nsdState by viewModel.nsdState.collectAsStateWithLifecycle()
    val shizukuStatus by viewModel.shizukuStatus.collectAsStateWithLifecycle()
    val adbBadge by viewModel.adbBadge.collectAsStateWithLifecycle()
    val snapshot by viewModel.protectionSnapshot.collectAsStateWithLifecycle()
    val isVietnamRegion by viewModel.isVietnamRegion.collectAsStateWithLifecycle()
    val shouldRequestStartupXiaomi by viewModel.shouldRequestStartupXiaomiPermissions.collectAsStateWithLifecycle()

    val currentLang = remember(prefs.appLanguage) { resolveLanguage(prefs.appLanguage) }
    val strings = remember(currentLang) { getAppStrings(currentLang) }
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var showLanguagePicker by remember { mutableStateOf(false) }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                viewModel.onAppResumed()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            viewModel.setPersistentNotificationEnabled(true)
        }
    }

    val pairingNotificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { _ ->
        viewModel.startNotificationPairingAndOpenDevSettings()
    }

    LaunchedEffect(shouldRequestStartupXiaomi) {
        if (shouldRequestStartupXiaomi) {
            viewModel.consumeStartupXiaomiPermissionPrompt()
            onRequestXiaomiPermissions(false)
        }
    }

    LaunchedEffect(Unit) {
        viewModel.events.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    BackHandler(enabled = currentTab != MainTab.Home) {
        viewModel.selectTab(MainTab.Home)
    }

    FCMZeroTheme(darkTheme = prefs.isDarkTheme) {
        LiquidMeshBackground {
            Scaffold(
                containerColor = Color.Transparent,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                snackbarHost = {
                    SnackbarHost(
                        hostState = snackbarHostState,
                        modifier = Modifier.padding(bottom = 84.dp)
                    )
                }
            ) { _ ->
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        LiquidGlassTopBar(
                            strings = strings,
                            appLanguage = currentLang,
                            isDarkTheme = prefs.isDarkTheme,
                            onToggleLanguage = { showLanguagePicker = true },
                            onToggleTheme = viewModel::toggleTheme
                        )

                        Crossfade(
                            targetState = currentTab,
                            modifier = Modifier.weight(1f),
                            label = "main_tab_crossfade"
                        ) { tab ->
                            when (tab) {
                                MainTab.Home -> HomeScreen(
                                    strings = strings,
                                    homeState = homeState,
                                    nsdState = nsdState,
                                    shizukuStatus = shizukuStatus,
                                    adbBadge = adbBadge,
                                    snapshot = snapshot,
                                    selectedPackages = prefs.selectedPackages,
                                    onOpenPairingSheet = viewModel::openPairingSheet,
                                    onClosePairingSheet = viewModel::closePairingSheet,
                                    onSearchQueryChange = viewModel::updateSearchQuery,
                                    onToggleShowSystemApps = viewModel::toggleShowSystemApps,
                                    onTogglePackage = viewModel::togglePackageSelection,
                                    onUpdateHost = viewModel::updateManualHost,
                                    onUpdatePairingPort = viewModel::updateManualPairingPort,
                                    onUpdateConnectPort = viewModel::updateManualConnectPort,
                                    onUpdatePairingCode = viewModel::updatePairingCode,
                                    onPairNow = viewModel::pairWirelessAdb,
                                    onOpenDevOptions = viewModel::openDeveloperSettings,
                                    onStartNotificationPairing = {
                                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                            val granted = ContextCompat.checkSelfPermission(
                                                context,
                                                Manifest.permission.POST_NOTIFICATIONS
                                            ) == PackageManager.PERMISSION_GRANTED
                                            if (granted) {
                                                viewModel.startNotificationPairingAndOpenDevSettings()
                                            } else {
                                                pairingNotificationPermissionLauncher.launch(
                                                    Manifest.permission.POST_NOTIFICATIONS
                                                )
                                            }
                                        } else {
                                            viewModel.startNotificationPairingAndOpenDevSettings()
                                        }
                                    },
                                    onRunAutoFullFix = viewModel::runFixForSelectedApps,
                                    onRunShizukuFix = viewModel::runFullFixViaShizuku,
                                    onRequestUnrestrictedBackground = viewModel::requestUnrestrictedBackground,
                                    onRequestWriteSettingsAndXiaomi = viewModel::requestWriteSettingsAndXiaomiPermissions,
                                    onOpenXiaomiPermEditor = viewModel::openXiaomiAppPermEditor,
                                    onDismissSecurityDialog = viewModel::dismissSecurityDialog
                                )
                                MainTab.Device -> DeviceScreen(
                                    strings = strings,
                                    snapshot = snapshot,
                                    previewDonateTab = prefs.previewDonateTab,
                                    onProtectNow = viewModel::protectNowFromDeviceTab,
                                    onOpenMiuiAutostart = viewModel::openMiuiAutostart,
                                    onToggleAutoProtection = viewModel::setAutoProtectionEnabled,
                                    onTogglePersistentNotification = { enabled ->
                                        if (enabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                            val granted = ContextCompat.checkSelfPermission(
                                                context,
                                                Manifest.permission.POST_NOTIFICATIONS
                                            ) == PackageManager.PERMISSION_GRANTED
                                            if (granted) {
                                                viewModel.setPersistentNotificationEnabled(true)
                                            } else {
                                                notificationPermissionLauncher.launch(
                                                    Manifest.permission.POST_NOTIFICATIONS
                                                )
                                            }
                                        } else {
                                            viewModel.setPersistentNotificationEnabled(enabled)
                                        }
                                    },
                                    onTogglePreviewDonate = viewModel::setPreviewDonateTab,
                                    onGrantXiaomiFullPermissions = {
                                        onRequestXiaomiPermissions(true)
                                    },
                                    onWakeFcmNow = viewModel::wakeFcmNow,
                                    onOpenFcmDiagnostics = viewModel::openFcmDiagnostics
                                )
                                MainTab.Donate -> DonateScreen(
                                    strings = strings,
                                    onSaveQrToGallery = viewModel::saveDonateQrToGallery,
                                    onShowMessage = viewModel::emitToastMessage
                                )
                            }
                        }
                    }

                    LiquidGlassBottomBar(
                        currentTab = currentTab,
                        showDonateTab = isVietnamRegion || prefs.previewDonateTab,
                        strings = strings,
                        onSelectTab = viewModel::selectTab,
                        modifier = Modifier.align(Alignment.BottomCenter)
                    )
                }
            }
        }
    }

    if (showLanguagePicker) {
        LanguagePickerDialog(
            strings = strings,
            currentLanguageCode = currentLang.code,
            onSelectLanguage = { lang ->
                viewModel.setAppLanguage(lang)
            },
            onDismiss = { showLanguagePicker = false }
        )
    }
}
