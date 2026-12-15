package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BatterySaver
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.system.DeviceProtectionSnapshot
import com.example.ui.AppStrings
import com.example.ui.theme.LocalLiquidPalette

@Composable
fun FirstLaunchSetupCard(
    strings: AppStrings,
    snapshot: DeviceProtectionSnapshot,
    onRequestUnrestrictedBackground: () -> Unit,
    onRequestWriteSettingsAndXiaomi: () -> Unit,
    onOpenXiaomiPermEditor: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalLiquidPalette.current

    LiquidGlassCard(
        elevated = true,
        modifier = modifier
            .fillMaxWidth()
            .testTag("first_launch_setup_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            palette.statusAmber.copy(alpha = 0.14f),
                            palette.accentCyan.copy(alpha = 0.08f),
                            Color.Transparent
                        )
                    )
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(palette.statusAmber.copy(alpha = 0.18f))
                        .border(1.dp, palette.statusAmber.copy(alpha = 0.65f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Security,
                        contentDescription = strings.setupCardTitle,
                        tint = palette.statusAmber,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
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

            // Status pills
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                SetupStatusRow(
                    label = strings.setupBatteryStepLabel,
                    granted = snapshot.batteryOptimizationIgnored,
                    grantedText = strings.grantedLabel,
                    pendingText = strings.noLabel
                )
                SetupStatusRow(
                    label = strings.setupWriteSettingsStepLabel,
                    granted = snapshot.writeSettingsGranted,
                    grantedText = strings.grantedLabel,
                    pendingText = strings.noLabel
                )
            }

            // Button 1: Unrestricted Background
            Button(
                onClick = onRequestUnrestrictedBackground,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (snapshot.batteryOptimizationIgnored) {
                        palette.statusGreen.copy(alpha = 0.22f)
                    } else {
                        MaterialTheme.colorScheme.primary
                    },
                    contentColor = if (snapshot.batteryOptimizationIgnored) {
                        palette.statusGreen
                    } else {
                        MaterialTheme.colorScheme.onPrimary
                    }
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("setup_battery_button")
            ) {
                Icon(
                    imageVector = if (snapshot.batteryOptimizationIgnored) {
                        Icons.Filled.CheckCircle
                    } else {
                        Icons.Filled.BatterySaver
                    },
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = strings.setupBatteryButton,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Button 2: WRITE_SETTINGS + Xiaomi APP_PERM_EDITOR
            Button(
                onClick = onRequestWriteSettingsAndXiaomi,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (snapshot.writeSettingsGranted) {
                        palette.statusGreen.copy(alpha = 0.22f)
                    } else {
                        MaterialTheme.colorScheme.tertiary
                    },
                    contentColor = if (snapshot.writeSettingsGranted) {
                        palette.statusGreen
                    } else {
                        MaterialTheme.colorScheme.onTertiary
                    }
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("setup_write_settings_button")
            ) {
                Icon(
                    imageVector = if (snapshot.writeSettingsGranted) {
                        Icons.Filled.CheckCircle
                    } else {
                        Icons.Filled.Settings
                    },
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = strings.setupWriteSettingsButton,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            OutlinedButton(
                onClick = onOpenXiaomiPermEditor,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("setup_xiaomi_editor_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.Security,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = strings.setupOpenXiaomiEditorButton,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // HyperOS Restricted Settings Note
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(palette.accentCyan.copy(alpha = 0.10f))
                    .border(
                        width = 1.dp,
                        color = palette.accentCyan.copy(alpha = 0.30f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(10.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Filled.Info,
                    contentDescription = null,
                    tint = palette.accentCyan,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = strings.setupRestrictedNote,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.88f)
                )
            }
        }
    }
}

@Composable
private fun SetupStatusRow(
    label: String,
    granted: Boolean,
    grantedText: String,
    pendingText: String
) {
    val palette = LocalLiquidPalette.current
    val statusColor = if (granted) palette.statusGreen else palette.statusAmber

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = if (granted) Icons.Filled.CheckCircle else Icons.Filled.Warning,
                contentDescription = null,
                tint = statusColor,
                modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = if (granted) grantedText else pendingText,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = statusColor
        )
    }
}
