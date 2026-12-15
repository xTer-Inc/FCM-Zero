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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BatteryAlert
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.system.DeviceProtectionSnapshot
import com.example.system.GmsDiagnosticStatus
import com.example.system.InstalledAppInfo
import com.example.ui.AppStrings
import com.example.ui.HomeUiState
import com.example.ui.components.GlowingPillButton
import com.example.ui.components.LiquidGlassCard
import com.example.ui.theme.LocalLiquidPalette
import com.example.ui.theme.MonoFontFamily

@Composable
fun HomeScreen(
    strings: AppStrings,
    homeState: HomeUiState,
    snapshot: DeviceProtectionSnapshot,
    selectedPackages: Set<String>,
    onSearchQueryChange: (String) -> Unit,
    onToggleShowSystemApps: () -> Unit,
    onTogglePackage: (String) -> Unit,
    onLaunchFcmDiagnostics: () -> Unit,
    onOpenGmsBatterySettings: () -> Unit,
    onOpenAppDetails: (String) -> Unit,
    onRequestWriteSettings: () -> Unit,
    onRequestIgnoreBattery: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalLiquidPalette.current

    val milletPackages = remember(snapshot.rawMilletNoRestrict) {
        com.example.system.SystemProtectionHelper.parseMilletPackages(snapshot.rawMilletNoRestrict).toSet()
    }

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
                        contentPadding = PaddingValues(top = 8.dp, bottom = 120.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // 1. Google Play Services FCM Diagnostics & Continuous GPS Card
                        item(key = "fcm_diagnostics_card") {
                            FcmDiagnosticsCard(
                                strings = strings,
                                gmsStatus = homeState.gmsStatus,
                                onLaunchFcmDiagnostics = onLaunchFcmDiagnostics,
                                onOpenGmsBatterySettings = onOpenGmsBatterySettings
                            )
                        }

                        // 2. Clean First-Launch Setup Card if Write Settings or Battery needed
                        if (snapshot.needsFirstLaunchSetup) {
                            item(key = "clean_setup_card") {
                                CleanFirstLaunchCard(
                                    strings = strings,
                                    snapshot = snapshot,
                                    onRequestWriteSettings = onRequestWriteSettings,
                                    onRequestIgnoreBattery = onRequestIgnoreBattery
                                )
                            }
                        }

                        // 3. Search + Filter Card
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
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = palette.accentCyan.copy(alpha = 0.25f),
                                                selectedLabelColor = palette.accentCyan
                                            ),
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

                        // 4. App List Items or Empty State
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
                                AppItemRow(
                                    app = app,
                                    checked = selectedPackages.contains(app.packageName) ||
                                        milletPackages.contains(app.packageName),
                                    onToggle = { onTogglePackage(app.packageName) },
                                    onOpenDetails = { onOpenAppDetails(app.packageName) }
                                )
                            }
                        }

                        // 5. Copyright Footer inside LazyColumn
                        item(key = "home_copyright_footer") {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 16.dp, bottom = 32.dp),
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
        }
    }
}

@Composable
private fun FcmDiagnosticsCard(
    strings: AppStrings,
    gmsStatus: GmsDiagnosticStatus,
    onLaunchFcmDiagnostics: () -> Unit,
    onOpenGmsBatterySettings: () -> Unit
) {
    val palette = LocalLiquidPalette.current

    LiquidGlassCard(
        elevated = true,
        cornerRadius = 24.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            // Header Row with Host Status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(palette.accentCyan.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Bolt,
                            contentDescription = null,
                            tint = palette.accentCyan,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = strings.fcmDiagnosticsCardTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = strings.fcmDiagnosticsSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.subtleText
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Status Grid Pills
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusBadgePill(
                    icon = Icons.Filled.CheckCircle,
                    label = "mtalk.google.com:5228",
                    color = palette.statusGreen,
                    modifier = Modifier.weight(1f)
                )
                StatusBadgePill(
                    icon = Icons.Filled.MyLocation,
                    label = "GPS & Location Hub",
                    color = palette.accentCyan,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusBadgePill(
                    icon = Icons.Filled.Shield,
                    label = "ADM (Tìm thiết bị)",
                    color = palette.statusGreen,
                    modifier = Modifier.weight(1f)
                )
                StatusBadgePill(
                    icon = Icons.Filled.Tune,
                    label = strings.gmsWhitelistedLabel(gmsStatus.totalWhitelistedCount),
                    color = palette.accentCyan,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Primary Button: Launch Native GMS FCM Diagnostics Screen
            GlowingPillButton(
                text = strings.launchFcmDiagnosticsButton,
                onClick = onLaunchFcmDiagnostics,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("launch_fcm_diagnostics_button")
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Secondary Button: Open GMS App Info for Battery "No restrictions" and Location "All the time"
            OutlinedButton(
                onClick = onOpenGmsBatterySettings,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("open_gms_battery_settings_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = null,
                    tint = palette.accentCyan,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = strings.openGmsBatterySettingsButton,
                    style = MaterialTheme.typography.labelMedium,
                    color = palette.accentCyan
                )
            }
        }
    }
}

@Composable
private fun StatusBadgePill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    color: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(color.copy(alpha = 0.12f))
            .padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(14.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontFamily = MonoFontFamily),
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun CleanFirstLaunchCard(
    strings: AppStrings,
    snapshot: DeviceProtectionSnapshot,
    onRequestWriteSettings: () -> Unit,
    onRequestIgnoreBattery: () -> Unit
) {
    val palette = LocalLiquidPalette.current

    LiquidGlassCard(
        elevated = true,
        cornerRadius = 20.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.Warning,
                    contentDescription = null,
                    tint = palette.statusAmber,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = strings.setupCardTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = strings.setupCardSubtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.subtleText
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Step 1: Battery
            if (!snapshot.batteryOptimizationIgnored) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = strings.setupBatteryStepLabel,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    Button(
                        onClick = onRequestIgnoreBattery,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.testTag("grant_battery_button")
                    ) {
                        Text(strings.setupBatteryButton, style = MaterialTheme.typography.labelSmall)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Step 2: Write Settings
            if (!snapshot.writeSettingsGranted) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = strings.setupWriteSettingsStepLabel,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    Button(
                        onClick = onRequestWriteSettings,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.testTag("grant_write_settings_button")
                    ) {
                        Text(strings.setupWriteSettingsButton, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun AppItemRow(
    app: InstalledAppInfo,
    checked: Boolean,
    onToggle: () -> Unit,
    onOpenDetails: () -> Unit
) {
    val palette = LocalLiquidPalette.current

    LiquidGlassCard(
        cornerRadius = 16.dp,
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
            // Checkbox for instant toggle into MILLET_NO_RESTRICT_APP
            Checkbox(
                checked = checked,
                onCheckedChange = { onToggle() },
                modifier = Modifier.testTag("app_checkbox_${app.packageName}")
            )

            Spacer(modifier = Modifier.width(4.dp))

            // App Icon
            if (app.iconBitmap != null) {
                Image(
                    bitmap = app.iconBitmap,
                    contentDescription = app.label,
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(10.dp))
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(palette.glassFillElevated),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = app.label.take(1),
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.accentCyan
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Label & Package (tap row to open App Info & Battery Settings)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable(onClick = onOpenDetails)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = app.label,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (app.isSystemApp) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "SYS",
                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = MonoFontFamily),
                            color = palette.subtleText,
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(palette.subtleText.copy(alpha = 0.15f))
                                .padding(horizontal = 4.dp, vertical = 1.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = app.packageName,
                    style = MaterialTheme.typography.bodySmall.copy(fontFamily = MonoFontFamily),
                    color = palette.subtleText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // 1-Tap App Details / Battery Button
            IconButton(
                onClick = onOpenDetails,
                modifier = Modifier.testTag("app_details_button_${app.packageName}")
            ) {
                Icon(
                    imageVector = Icons.Filled.OpenInNew,
                    contentDescription = "Open App Details & Battery Settings",
                    tint = palette.accentCyan,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
