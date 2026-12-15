package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeveloperMode
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WifiTethering
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.adb.FixExecutionSummary
import com.example.adb.NsdDiscoveryState
import com.example.adb.ShizukuStatus
import com.example.system.DeviceProtectionSnapshot
import com.example.system.InstalledAppInfo
import com.example.ui.AdbConnectionBadge
import com.example.ui.AppStrings
import com.example.ui.HomeUiState
import com.example.ui.components.FirstLaunchSetupCard
import com.example.ui.components.GlowingPillButton
import com.example.ui.components.LiquidGlassCard
import com.example.ui.theme.LocalLiquidPalette
import com.example.ui.theme.MonoFontFamily

@Composable
fun HomeScreen(
    strings: AppStrings,
    homeState: HomeUiState,
    nsdState: NsdDiscoveryState,
    shizukuStatus: ShizukuStatus,
    adbBadge: AdbConnectionBadge,
    snapshot: DeviceProtectionSnapshot,
    selectedPackages: Set<String>,
    onOpenPairingSheet: () -> Unit,
    onClosePairingSheet: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onToggleShowSystemApps: () -> Unit,
    onTogglePackage: (String) -> Unit,
    onUpdateHost: (String) -> Unit,
    onUpdatePairingPort: (String) -> Unit,
    onUpdateConnectPort: (String) -> Unit,
    onUpdatePairingCode: (String) -> Unit,
    onPairNow: () -> Unit,
    onOpenDevOptions: () -> Unit,
    onStartNotificationPairing: () -> Unit,
    onRunAutoFullFix: () -> Unit,
    onRunShizukuFix: () -> Unit,
    onRequestUnrestrictedBackground: () -> Unit,
    onRequestWriteSettingsAndXiaomi: () -> Unit,
    onOpenXiaomiPermEditor: () -> Unit,
    onDismissSecurityDialog: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalLiquidPalette.current

    val filteredApps = remember(
        homeState.apps,
        homeState.searchQuery,
        homeState.showSystemApps
    ) {
        val query = homeState.searchQuery.trim()
        homeState.apps.filter { app ->
            val typeOk = homeState.showSystemApps || !app.isSystemApp
            val queryOk = query.isEmpty() ||
                app.label.contains(query, ignoreCase = true) ||
                app.packageName.contains(query, ignoreCase = true)
            typeOk && queryOk
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            when {
                homeState.isLoadingApps -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 140.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // 1. Wireless ADB Status Card
                        item(key = "adb_status_card") {
                            AdbStatusCard(
                                strings = strings,
                                adbBadge = adbBadge,
                                nsdState = nsdState,
                                shizukuStatus = shizukuStatus,
                                isBusy = homeState.fixProgress != null,
                                onClick = onOpenPairingSheet,
                                onStartNotificationPairing = onStartNotificationPairing,
                                onRunShizukuFix = onRunShizukuFix
                            )
                        }

                        // 2. Live Progress Banner if running
                        if (homeState.fixProgress != null) {
                            item(key = "fix_progress_banner") {
                                homeState.fixProgress?.let { prog ->
                                    LiquidGlassCard(
                                        elevated = true,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(16.dp)) {
                                            Text(
                                                text = strings.applyingProgressTitle,
                                                style = MaterialTheme.typography.titleMedium,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Spacer(modifier = Modifier.height(6.dp))
                                            Text(
                                                text = prog.currentLabel,
                                                style = MaterialTheme.typography.bodySmall.copy(fontFamily = MonoFontFamily),
                                                color = palette.accentCyan
                                            )
                                            Spacer(modifier = Modifier.height(10.dp))
                                            LinearProgressIndicator(
                                                progress = {
                                                    (prog.stepIndex.toFloat() / prog.totalSteps.coerceAtLeast(1)).coerceIn(0f, 1f)
                                                },
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(6.dp)
                                                    .clip(CircleShape)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // 3. First-Launch Setup Card if needed
                        if (snapshot.needsFirstLaunchSetup) {
                            item(key = "first_launch_setup_card") {
                                FirstLaunchSetupCard(
                                    strings = strings,
                                    snapshot = snapshot,
                                    onRequestUnrestrictedBackground = onRequestUnrestrictedBackground,
                                    onRequestWriteSettingsAndXiaomi = onRequestWriteSettingsAndXiaomi,
                                    onOpenXiaomiPermEditor = onOpenXiaomiPermEditor
                                )
                            }
                        }

                        // 4. Search + Filter Card
                        item(key = "search_filter_card") {
                            LiquidGlassCard(
                                modifier = Modifier.fillMaxWidth(),
                                cornerRadius = 20.dp
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    OutlinedTextField(
                                        value = homeState.searchQuery,
                                        onValueChange = onSearchQueryChange,
                                        placeholder = {
                                            Text(
                                                text = strings.searchAppsHint,
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                        },
                                        leadingIcon = {
                                            Icon(Icons.Filled.Search, contentDescription = strings.searchAppsHint)
                                        },
                                        trailingIcon = {
                                            if (homeState.searchQuery.isNotEmpty()) {
                                                IconButton(onClick = { onSearchQueryChange("") }) {
                                                    Icon(Icons.Filled.Close, contentDescription = strings.closeLabel)
                                                }
                                            }
                                        },
                                        singleLine = true,
                                        shape = RoundedCornerShape(16.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("app_search_input")
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        FilterChip(
                                            selected = homeState.showSystemApps,
                                            onClick = onToggleShowSystemApps,
                                            label = {
                                                Text(
                                                    text = if (homeState.showSystemApps) strings.filterAllApps else strings.filterUserApps,
                                                    style = MaterialTheme.typography.labelMedium
                                                )
                                            },
                                            modifier = Modifier.testTag("filter_system_apps_chip")
                                        )

                                        Text(
                                            text = strings.selectedAppsCount(selectedPackages.size),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = palette.accentCyan
                                        )
                                    }
                                }
                            }
                        }

                        // 5. App List Items or Empty State
                        if (filteredApps.isEmpty()) {
                            item(key = "empty_apps_card") {
                                LiquidGlassCard(
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(24.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Search,
                                            contentDescription = null,
                                            tint = palette.subtleText,
                                            modifier = Modifier.size(36.dp)
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = strings.noAppsFound,
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = palette.subtleText
                                        )
                                    }
                                }
                            }
                        } else {
                            items(filteredApps, key = { it.packageName }) { app ->
                                AppSelectionRow(
                                    app = app,
                                    checked = selectedPackages.contains(app.packageName),
                                    onToggle = { onTogglePackage(app.packageName) }
                                )
                            }
                        }

                        // 6. Copyright Footer inside LazyColumn
                        item(key = "home_copyright_footer") {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 12.dp, bottom = 40.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = strings.copyrightFooter,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f),
                                    modifier = Modifier.testTag("copyright_footer")
                                )
                            }
                        }
                    }
                }
            }

            // Glowing Pill Action CTA pinned cleanly above the bottom bar
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(bottom = 92.dp)
            ) {
                GlowingPillButton(
                    text = strings.applyFullFixButton(selectedPackages.size),
                    onClick = onRunAutoFullFix,
                    enabled = homeState.fixProgress == null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("apply_full_fix_button")
                )
            }
        }
    }

    if (homeState.isPairingSheetOpen) {
        WirelessPairingDialog(
            strings = strings,
            homeState = homeState,
            nsdState = nsdState,
            onDismiss = onClosePairingSheet,
            onUpdateHost = onUpdateHost,
            onUpdatePairingPort = onUpdatePairingPort,
            onUpdateConnectPort = onUpdateConnectPort,
            onUpdatePairingCode = onUpdatePairingCode,
            onPairNow = onPairNow,
            onOpenDevOptions = onOpenDevOptions,
            onStartNotificationPairing = onStartNotificationPairing
        )
    }

    homeState.fixSummaryDialog?.let { summary ->
        SecurityCompletionDialog(
            strings = strings,
            summary = summary,
            onVerifyTurnOffDevOptions = {
                onDismissSecurityDialog()
                onOpenDevOptions()
            },
            onOpenDevOptions = onOpenDevOptions,
            onDismiss = onDismissSecurityDialog
        )
    }
}

@Composable
private fun AdbStatusCard(
    strings: AppStrings,
    adbBadge: AdbConnectionBadge,
    nsdState: NsdDiscoveryState,
    shizukuStatus: ShizukuStatus,
    isBusy: Boolean,
    onClick: () -> Unit,
    onStartNotificationPairing: () -> Unit,
    onRunShizukuFix: () -> Unit
) {
    val palette = LocalLiquidPalette.current
    val (badgeLabel, subtitle, statusColor, icon) = when (adbBadge) {
        AdbConnectionBadge.ReadyPaired -> Quad(
            strings.adbReadyPaired,
            strings.adbStatusSubtitleReady,
            palette.accentCyan,
            Icons.Filled.WifiTethering
        )
        AdbConnectionBadge.DisconnectedSafeForBanking -> Quad(
            strings.adbDisconnectedSafe,
            strings.adbStatusSubtitleSafe,
            palette.statusGreen,
            Icons.Filled.VerifiedUser
        )
        AdbConnectionBadge.TapToPair -> Quad(
            strings.adbTapToPair,
            strings.adbStatusSubtitlePair,
            palette.statusAmber,
            Icons.Filled.Link
        )
    }

    LiquidGlassCard(
        elevated = true,
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("adb_status_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(statusColor.copy(alpha = 0.18f))
                        .border(1.dp, statusColor.copy(alpha = 0.65f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = badgeLabel,
                        tint = statusColor,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = badgeLabel,
                        style = MaterialTheme.typography.titleMedium,
                        color = statusColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.subtleText,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    nsdState.connectEndpoint?.let { ep ->
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "mDNS: ${ep.host}:${ep.port}",
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.accentCyan
                        )
                    }
                    if (shizukuStatus.isServiceRunning) {
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = strings.shizukuReadyLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.statusGreen
                        )
                    }
                }
            }

            if (adbBadge != AdbConnectionBadge.ReadyPaired) {
                OutlinedButton(
                    onClick = onStartNotificationPairing,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("start_notification_pairing_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.WifiTethering,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = strings.notificationPairingButton,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // 1-Tap Shizuku Fallback Pill Button (Zero-Error Backup)
            val shizukuAccent = if (shizukuStatus.isServiceRunning) palette.statusGreen else palette.accentCyan
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(shizukuAccent.copy(alpha = if (shizukuStatus.isServiceRunning) 0.18f else 0.10f))
                    .border(
                        width = 1.dp,
                        color = shizukuAccent.copy(alpha = if (shizukuStatus.isServiceRunning) 0.70f else 0.38f),
                        shape = RoundedCornerShape(24.dp)
                    )
                    .clickable(enabled = !isBusy, onClick = onRunShizukuFix)
                    .padding(horizontal = 16.dp)
                    .testTag("shizuku_fallback_button"),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Bolt,
                        contentDescription = strings.shizukuFallbackButton,
                        tint = shizukuAccent,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = strings.shizukuFallbackButton,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = if (shizukuStatus.isServiceRunning) shizukuAccent else MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun AppSelectionRow(
    app: InstalledAppInfo,
    checked: Boolean,
    onToggle: () -> Unit
) {
    val palette = LocalLiquidPalette.current
    val iconBitmap = app.iconBitmap

    LiquidGlassCard(
        cornerRadius = 18.dp,
        elevated = checked,
        onClick = onToggle,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("app_row_${app.packageName}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (iconBitmap != null) {
                Image(
                    bitmap = iconBitmap,
                    contentDescription = app.label,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Shield,
                        contentDescription = app.label,
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = app.label,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = app.packageName,
                    style = MaterialTheme.typography.labelSmall,
                    color = palette.subtleText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Checkbox(
                checked = checked,
                onCheckedChange = { onToggle() },
                modifier = Modifier.testTag("app_checkbox_${app.packageName}")
            )
        }
    }
}

@Composable
private fun WirelessPairingDialog(
    strings: AppStrings,
    homeState: HomeUiState,
    nsdState: NsdDiscoveryState,
    onDismiss: () -> Unit,
    onUpdateHost: (String) -> Unit,
    onUpdatePairingPort: (String) -> Unit,
    onUpdateConnectPort: (String) -> Unit,
    onUpdatePairingCode: (String) -> Unit,
    onPairNow: () -> Unit,
    onOpenDevOptions: () -> Unit,
    onStartNotificationPairing: () -> Unit
) {
    val palette = LocalLiquidPalette.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = strings.pairingDialogTitle,
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = strings.pairingDialogSubtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.subtleText
                )

                Button(
                    onClick = onStartNotificationPairing,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("notification_pairing_dev_button")
                ) {
                    Icon(Icons.Filled.WifiTethering, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(strings.notificationPairingButton)
                }

                Text(
                    text = strings.notificationPairingHint,
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.accentCyan
                )

                OutlinedButton(
                    onClick = onOpenDevOptions,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("open_dev_options_pairing_button")
                ) {
                    Icon(Icons.Filled.DeveloperMode, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(strings.openDevOptionsButton)
                }

                nsdState.pairingEndpoint?.let { ep ->
                    Text(
                        text = "${strings.pairingEndpointLabel}: ${ep.host}:${ep.port}",
                        style = MaterialTheme.typography.labelSmall,
                        color = palette.accentCyan
                    )
                }
                nsdState.connectEndpoint?.let { ep ->
                    Text(
                        text = "${strings.connectEndpointLabel}: ${ep.host}:${ep.port}",
                        style = MaterialTheme.typography.labelSmall,
                        color = palette.statusGreen
                    )
                }

                OutlinedTextField(
                    value = homeState.manualHost,
                    onValueChange = onUpdateHost,
                    label = { Text(strings.hostLabel) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = homeState.manualPairingPort,
                        onValueChange = onUpdatePairingPort,
                        label = { Text(strings.pairingPortLabel) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = homeState.manualConnectPort,
                        onValueChange = onUpdateConnectPort,
                        label = { Text(strings.connectPortLabel) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }

                OutlinedTextField(
                    value = homeState.pairingCode,
                    onValueChange = onUpdatePairingCode,
                    label = { Text(strings.pairingCodeLabel) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("pairing_code_input")
                )

                homeState.pairingError?.let { err ->
                    Text(
                        text = err,
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.statusRed
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onPairNow,
                enabled = !homeState.isPairingInProgress,
                modifier = Modifier.testTag("pair_now_button")
            ) {
                if (homeState.isPairingInProgress) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(strings.pairingInProgress)
                } else {
                    Text(strings.pairNowButton)
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.closeLabel)
            }
        }
    )
}

@Composable
private fun SecurityCompletionDialog(
    strings: AppStrings,
    summary: FixExecutionSummary,
    onVerifyTurnOffDevOptions: () -> Unit,
    onOpenDevOptions: () -> Unit,
    onDismiss: () -> Unit
) {
    val palette = LocalLiquidPalette.current
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = if (summary.securityDebuggingLocked) Icons.Filled.Warning else Icons.Filled.Lock,
                contentDescription = strings.securityDialogTitle,
                tint = if (summary.securityDebuggingLocked) palette.statusAmber else palette.statusGreen,
                modifier = Modifier.size(32.dp)
            )
        },
        title = {
            Text(
                text = if (summary.securityDebuggingLocked) "Cần bật Cài đặt bảo mật" else strings.securityDialogTitle,
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (summary.securityDebuggingLocked) {
                    Text(
                        text = strings.securityDebuggingPrompt,
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.statusAmber,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Text(
                    text = strings.securityDialogBody,
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = strings.securityVerifiedItems,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                summary.logs.forEach { logLine ->
                    val isLock = logLine.contains("SECURITY LOCK", ignoreCase = true) || logLine.contains("WARN")
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (isLock) Icons.Filled.Warning else Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = if (isLock) palette.statusAmber else palette.statusGreen,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = logLine,
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }
        },
        confirmButton = {
            if (summary.securityDebuggingLocked) {
                Button(
                    onClick = {
                        onDismiss()
                        onOpenDevOptions()
                    },
                    modifier = Modifier.testTag("security_debugging_button")
                ) {
                    Text(strings.securityDebuggingButton)
                }
            } else {
                Button(
                    onClick = onVerifyTurnOffDevOptions,
                    modifier = Modifier.testTag("verify_turn_off_dev_button")
                ) {
                    Text(strings.verifyTurnOffDevButton)
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.closeLabel)
            }
        }
    )
}

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)
