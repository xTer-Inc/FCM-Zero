package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class LiquidGlassPalette(
    val isDark: Boolean,
    val backgroundTop: Color,
    val backgroundBottom: Color,
    val meshOrbIndigo: Color,
    val meshOrbCyan: Color,
    val meshOrbMagenta: Color,
    val glassFill: Color,
    val glassFillElevated: Color,
    val glassBorderStart: Color,
    val glassBorderMid: Color,
    val glassBorderEnd: Color,
    val pillBarFill: Color,
    val statusGreen: Color,
    val statusAmber: Color,
    val statusRed: Color,
    val accentCyan: Color,
    val accentMagenta: Color,
    val subtleText: Color
) {
    val cardGlass: Color get() = glassFillElevated
}

private val DarkLiquidPalette = LiquidGlassPalette(
    isDark = true,
    backgroundTop = MidnightDeep,
    backgroundBottom = Color(0xFF070C26),
    meshOrbIndigo = Color(0x663B48DF),
    meshOrbCyan = Color(0x4400D4FF),
    meshOrbMagenta = Color(0x4AD946EF),
    glassFill = Color(0x2E151E44),
    glassFillElevated = Color(0x481B2654),
    glassBorderStart = Color(0x66FFFFFF),
    glassBorderMid = Color(0x5538BDF8),
    glassBorderEnd = Color(0x44D946EF),
    pillBarFill = Color(0xCC0C1330),
    statusGreen = EmeraldSafe,
    statusAmber = AmberAlert,
    statusRed = CrimsonAttention,
    accentCyan = CyanNeon,
    accentMagenta = MagentaAntigravity,
    subtleText = Color(0xFFB3C0E0)
)

private val LightLiquidPalette = LiquidGlassPalette(
    isDark = false,
    backgroundTop = IcePearlBackground,
    backgroundBottom = Color(0xFFE3ECFF),
    meshOrbIndigo = Color(0x4A818CF8),
    meshOrbCyan = Color(0x4A38BDF8),
    meshOrbMagenta = Color(0x3DE879F9),
    glassFill = Color(0xB8FFFFFF),
    glassFillElevated = Color(0xDEFFFFFF),
    glassBorderStart = Color(0xEEFFFFFF),
    glassBorderMid = Color(0x7738BDF8),
    glassBorderEnd = Color(0x66C084FC),
    pillBarFill = Color(0xE8F5F8FF),
    statusGreen = Color(0xFF059669),
    statusAmber = Color(0xFFD97706),
    statusRed = Color(0xFFDC2626),
    accentCyan = SkyCyanDeep,
    accentMagenta = MagentaCrystal,
    subtleText = SlateMuted
)

val LocalLiquidPalette = staticCompositionLocalOf { DarkLiquidPalette }

private val DarkColorScheme = darkColorScheme(
    primary = CyanNeon,
    onPrimary = MidnightDeep,
    primaryContainer = Color(0xFF1B2B65),
    onPrimaryContainer = Color(0xFFE0F2FE),
    secondary = MagentaAntigravity,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF3E1959),
    onSecondaryContainer = Color(0xFFFAE8FF),
    tertiary = IndigoElectric,
    onTertiary = Color.White,
    background = MidnightDeep,
    onBackground = Color(0xFFF1F5F9),
    surface = MidnightSurface,
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = Color(0xFF172047),
    onSurfaceVariant = Color(0xFFBAC7E6),
    outline = Color(0x4494A3B8)
)

private val LightColorScheme = lightColorScheme(
    primary = IndigoCrystal,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE0E7FF),
    onPrimaryContainer = Color(0xFF1E1B4B),
    secondary = MagentaCrystal,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFAE8FF),
    onSecondaryContainer = Color(0xFF4A044E),
    tertiary = SkyCyanDeep,
    onTertiary = Color.White,
    background = IcePearlBackground,
    onBackground = SlateInk,
    surface = IcePearlSurface,
    onSurface = SlateInk,
    surfaceVariant = Color(0xFFE2E8F8),
    onSurfaceVariant = SlateMuted,
    outline = Color(0x6664748B)
)

@Composable
fun FCMZeroTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val liquidPalette = if (darkTheme) DarkLiquidPalette else LightLiquidPalette

    CompositionLocalProvider(LocalLiquidPalette provides liquidPalette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            content = content
        )
    }
}
