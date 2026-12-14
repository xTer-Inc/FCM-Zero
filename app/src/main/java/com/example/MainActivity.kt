package com.example

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.system.SystemProtectionHelper
import com.example.ui.FcmZeroViewModel
import com.example.ui.MainTab
import com.example.ui.components.LiquidGlassBottomBar
import com.example.ui.components.LiquidGlassTopBar
import com.example.ui.components.LiquidMeshBackground
import com.example.ui.getAppStrings
import com.example.ui.screens.DeviceScreen
import com.example.ui.screens.DonateScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.FCMZeroTheme

class MainActivity : ComponentActivity() {

    private val viewModel: FcmZeroViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FcmZeroApp(viewModel = viewModel)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.refreshSnapshot()
    }
}

@Composable
fun FcmZeroApp(viewModel: FcmZeroViewModel) {
    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val homeState by viewModel.homeState.collectAsStateWithLifecycle()
    val nsdState by viewModel.nsdState.collectAsStateWithLifecycle()
    val shizukuStatus by viewModel.shizukuStatus.collectAsStateWithLifecycle()
    val adbBadge by viewModel.adbBadge.collectAsStateWithLifecycle()
    val snapshot by viewModel.protectionSnapshot.collectAsStateWithLifecycle()
    val shouldRequestStartupXiaomi by viewModel.shouldRequestStartupXiaomiPermissions.collectAsStateWithLifecycle()

    val strings = remember(prefs.isVietnamese) { getAppStrings(prefs.isVietnamese) }
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    var pendingManualXiaomiEditor by remember { mutableStateOf(false) }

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

    val xiaomiBatchPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { _ ->
        val manual = pendingManualXiaomiEditor
        pendingManualXiaomiEditor = false
        if (manual || SystemProtectionHelper.hasAppPermEditor(context)) {
            viewModel.openXiaomiFullPermissions(fallbackAllowed = manual)
        } else {
            viewModel.refreshSnapshot()
        }
    }

    LaunchedEffect(shouldRequestStartupXiaomi) {
        if (shouldRequestStartupXiaomi) {
            viewModel.consumeStartupXiaomiPermissionPrompt()
            pendingManualXiaomiEditor = false
            xiaomiBatchPermissionLauncher.launch(SystemProtectionHelper.getStartupRuntimePermissions())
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
                            isVietnamese = prefs.isVietnamese,
                            isDarkTheme = prefs.isDarkTheme,
                            onToggleLanguage = viewModel::toggleLanguage,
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
                                    onRunAutoFullFix = viewModel::runAutoFullFix,
                                    onRunShizukuFix = viewModel::runFullFixViaShizuku,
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
                                        pendingManualXiaomiEditor = true
                                        xiaomiBatchPermissionLauncher.launch(
                                            SystemProtectionHelper.getStartupRuntimePermissions()
                                        )
                                    },
                                    onWakeFcmNow = viewModel::wakeFcmNow,
                                    onOpenFcmDiagnostics = viewModel::openFcmDiagnostics
                                )
                                MainTab.Donate -> DonateScreen(
                                    strings = strings,
                                    onSaveQrToGallery = viewModel::saveDonateQrToGallery
                                )
                            }
                        }
                    }

                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = strings.copyrightFooter,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f),
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .padding(bottom = 2.dp)
                                .testTag("copyright_footer")
                        )
                        LiquidGlassBottomBar(
                            currentTab = currentTab,
                            showDonateTab = viewModel.isVietnamRegion || prefs.previewDonateTab,
                            strings = strings,
                            onSelectTab = viewModel::selectTab
                        )
                    }
                }
            }
        }
    }
}
