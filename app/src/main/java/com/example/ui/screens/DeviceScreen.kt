package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.system.DeviceProtectionSnapshot
import com.example.ui.AppStrings
import com.example.ui.components.GlowingPillButton
import com.example.ui.components.LiquidGlassCard
import com.example.ui.theme.LocalLiquidPalette
import com.example.ui.theme.MonoFontFamily

@Composable
fun DeviceScreen(
    strings: AppStrings,
    snapshot: DeviceProtectionSnapshot,
    onProtectNow: () -> Unit,
    onOpenMiuiAutostart: () -> Unit,
    onToggleAutoProtection: (Boolean) -> Unit,
    onTogglePersistentNotification: (Boolean) -> Unit,
    onWakeFcmNow: () -> Unit,
    onOpenFcmDiagnostics: () -> Unit,
    onOpenGmsBatterySettings: () -> Unit,
    onCopyWhitelist: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalLiquidPalette.current
    val heroColor = if (snapshot.isOverallProtected) palette.statusGreen else palette.statusRed

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 8.dp, bottom = 120.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero Status Card
            item {
                LiquidGlassCard(
                    elevated = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("device_hero_card")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(
                                        heroColor.copy(alpha = 0.20f),
                                        Color.Transparent
                                    )
                                )
                            )
                            .padding(20.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(CircleShape)
                                    .background(heroColor.copy(alpha = 0.22f))
                                    .border(1.5.dp, heroColor, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (snapshot.isOverallProtected) {
                                        Icons.Filled.Shield
                                    } else {
                                        Icons.Filled.Warning
                                    },
                                    contentDescription = null,
                                    tint = heroColor,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (snapshot.isOverallProtected) {
                                        strings.heroProtected
                                    } else {
                                        strings.heroNeedsAttention
                                    },
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = heroColor
                                )
                                Text(
                                    text = if (snapshot.isOverallProtected) {
                                        strings.heroProtectedDesc
                                    } else {
                                        strings.heroNeedsAttentionDesc
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.subtleText
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        GlowingPillButton(
                            text = strings.protectNowButton,
                            onClick = onProtectNow,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("protect_now_button")
                        )
                    }
                }
            }

            // Status Grid 2x3
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatusGridTile(
                            title = strings.gridWhitelist,
                            value = if (snapshot.fcmZeroWhitelisted) strings.yesLabel else strings.noLabel,
                            isPositive = snapshot.fcmZeroWhitelisted,
                            modifier = Modifier.weight(1f)
                        )
                        StatusGridTile(
                            title = strings.gridAutostart,
                            value = if (snapshot.fcmZeroAutostartGranted) {
                                strings.yesLabel
                            } else if (snapshot.autostartCheckSupported) {
                                strings.noLabel
                            } else {
                                strings.openMiuiAutostart
                            },
                            isPositive = snapshot.fcmZeroAutostartGranted,
                            onClick = onOpenMiuiAutostart,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatusGridTile(
                            title = strings.gridSelfMaintenance,
                            value = if (snapshot.writeSettingsGranted) {
                                strings.grantedLabel
                            } else {
                                strings.noLabel
                            },
                            isPositive = snapshot.writeSettingsGranted,
                            modifier = Modifier.weight(1f)
                        )
                        StatusGridTile(
                            title = strings.gridAutoProtection,
                            value = if (snapshot.automaticProtectionEnabled) {
                                strings.enabledLabel
                            } else {
                                strings.disabledLabel
                            },
                            isPositive = snapshot.automaticProtectionEnabled,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatusGridTile(
                            title = strings.gridGmsItems,
                            value = if (snapshot.requiredGmsItemsReady) strings.yesLabel else strings.noLabel,
                            isPositive = snapshot.requiredGmsItemsReady,
                            modifier = Modifier.weight(1f)
                        )
                        StatusGridTile(
                            title = strings.gridBackgroundMode,
                            value = if (snapshot.persistentNotificationActive) strings.enabledLabel else strings.disabledLabel,
                            isPositive = snapshot.persistentNotificationActive,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Current whitelist value card with Copy button
            item {
                LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.Memory,
                                    contentDescription = null,
                                    tint = palette.accentCyan,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = strings.currentWhitelistTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            IconButton(onClick = onCopyWhitelist) {
                                Icon(
                                    imageVector = Icons.Filled.ContentCopy,
                                    contentDescription = "Copy Whitelist",
                                    tint = palette.accentCyan,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                                )
                                .padding(12.dp)
                        ) {
                            Text(
                                text = snapshot.rawMilletNoRestrict.ifBlank { strings.currentWhitelistEmpty },
                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = MonoFontFamily),
                                color = if (snapshot.rawMilletNoRestrict.isNotBlank()) {
                                    palette.accentCyan
                                } else {
                                    palette.subtleText
                                }
                            )
                        }
                    }
                }
            }

            // Protection Toggles Card
            item {
                LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = strings.protectionTogglesTitle,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        ToggleRow(
                            title = strings.autoProtectionTitle,
                            subtitle = strings.autoProtectionDesc,
                            checked = snapshot.automaticProtectionEnabled,
                            onCheckedChange = onToggleAutoProtection,
                            testTag = "auto_protection_switch"
                        )

                        ToggleRow(
                            title = strings.persistentNotificationTitle,
                            subtitle = strings.persistentNotificationDesc,
                            checked = snapshot.persistentNotificationActive,
                            onCheckedChange = onTogglePersistentNotification,
                            testTag = "persistent_notification_switch"
                        )
                    }
                }
            }

            // Diagnostic Tools Card
            item {
                LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = strings.toolsTitle,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        OutlinedButton(
                            onClick = onOpenFcmDiagnostics,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                        ) {
                            Icon(Icons.Filled.Bolt, contentDescription = null, tint = palette.accentCyan)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(strings.openFcmDiagnosticsButton, color = palette.accentCyan)
                        }

                        OutlinedButton(
                            onClick = onOpenGmsBatterySettings,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                        ) {
                            Icon(Icons.Filled.LocationOn, contentDescription = null, tint = palette.accentCyan)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(strings.openGmsBatterySettingsButton, color = palette.accentCyan)
                        }

                        Button(
                            onClick = onWakeFcmNow,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .testTag("wake_fcm_now_button")
                        ) {
                            Text(strings.wakeFcmNowButton)
                        }
                    }
                }
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "FCM Zero v${BuildConfig.VERSION_NAME}",
                        style = MaterialTheme.typography.labelSmall,
                        color = palette.subtleText.copy(alpha = 0.75f),
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("device_version_footer")
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = strings.copyrightFooter,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f),
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("copyright_footer")
                    )
                    Spacer(modifier = Modifier.height(40.dp))
                }
            }
        }
    }
}

@Composable
private fun StatusGridTile(
    title: String,
    value: String,
    isPositive: Boolean,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val palette = LocalLiquidPalette.current
    val accent = if (isPositive) palette.statusGreen else palette.statusAmber

    LiquidGlassCard(
        cornerRadius = 18.dp,
        onClick = onClick,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = palette.subtleText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall.copy(fontFamily = MonoFontFamily),
                fontWeight = FontWeight.Bold,
                color = accent,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTag: String
) {
    val palette = LocalLiquidPalette.current

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = palette.subtleText
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTag)
        )
    }
}
