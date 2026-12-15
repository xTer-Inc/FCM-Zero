package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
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
import com.example.ui.getAppStrings
import com.example.ui.resolveLanguage
import com.example.ui.screens.DeviceScreen
import com.example.ui.screens.DonateScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SetEditScreen
import com.example.ui.theme.FCMZeroTheme
import kotlinx.coroutines.launch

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
        viewModel.onAppResumed()
    }
}

@Composable
fun FcmZeroApp(
    viewModel: FcmZeroViewModel
) {
    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val homeState by viewModel.homeState.collectAsStateWithLifecycle()
    val setEditState by viewModel.setEditState.collectAsStateWithLifecycle()
    val snapshot by viewModel.protectionSnapshot.collectAsStateWithLifecycle()
    val isVietnamRegion by viewModel.isVietnamRegion.collectAsStateWithLifecycle()

    val currentLang = remember(prefs.appLanguage) { resolveLanguage(prefs.appLanguage) }
    val strings = remember(currentLang) { getAppStrings(currentLang) }
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val coroutineScope = rememberCoroutineScope()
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
                                    snapshot = snapshot,
                                    selectedPackages = prefs.selectedPackages,
                                    onSearchQueryChange = viewModel::updateSearchQuery,
                                    onToggleShowSystemApps = viewModel::toggleShowSystemApps,
                                    onTogglePackage = viewModel::togglePackage,
                                    onLaunchFcmDiagnostics = viewModel::launchFcmDiagnostics,
                                    onOpenGmsBatterySettings = viewModel::openGmsBatterySettings,
                                    onOpenAppDetails = viewModel::openAppDetails,
                                    onRequestWriteSettings = viewModel::openManageWriteSettings,
                                    onRequestIgnoreBattery = viewModel::requestIgnoreBatteryOptimizations
                                )
                                MainTab.SetEdit -> SetEditScreen(
                                    strings = strings,
                                    uiState = setEditState,
                                    onSelectTable = viewModel::selectSetEditTable,
                                    onSearchQueryChange = viewModel::updateSetEditSearch,
                                    onOpenEditDialog = viewModel::openEditSettingDialog,
                                    onCloseEditDialog = viewModel::closeEditSettingDialog,
                                    onOpenAddDialog = viewModel::openAddSettingDialog,
                                    onCloseAddDialog = viewModel::closeAddSettingDialog,
                                    onSaveSetting = viewModel::saveSetting,
                                    onDeleteSetting = viewModel::deleteSetting,
                                    onRefresh = viewModel::loadSettingsForCurrentTable,
                                    onRequestWriteSettings = viewModel::openManageWriteSettings
                                )
                                MainTab.Device -> DeviceScreen(
                                    strings = strings,
                                    snapshot = snapshot,
                                    onProtectNow = viewModel::enforceProtectionNow,
                                    onOpenMiuiAutostart = {
                                        SystemProtectionHelper.openMiuiAutostartSettings(context)
                                    },
                                    onToggleAutoProtection = viewModel::toggleAutoProtection,
                                    onTogglePersistentNotification = viewModel::togglePersistentNotification,
                                    onWakeFcmNow = viewModel::launchFcmDiagnostics,
                                    onOpenFcmDiagnostics = viewModel::launchFcmDiagnostics,
                                    onOpenGmsBatterySettings = viewModel::openGmsBatterySettings,
                                    onCopyWhitelist = viewModel::copyMilletWhitelistToClipboard
                                )
                                MainTab.Donate -> DonateScreen(
                                    strings = strings,
                                    onSaveQrToGallery = viewModel::saveDonateQrToGallery,
                                    onShowMessage = { msg ->
                                        coroutineScope.launch {
                                            snackbarHostState.showSnackbar(msg)
                                        }
                                    }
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
