package com.chemai.learn.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

private val ChemAiLightColors = lightColorScheme(
    primary = ChemAiPalette.Success,
    onPrimary = Color.White,
    primaryContainer = ChemAiPalette.MintSoft,
    onPrimaryContainer = Color(0xFF084B3C),
    secondary = Color(0xFF2E6E9E),
    onSecondary = Color.White,
    secondaryContainer = ChemAiPalette.Sky,
    onSecondaryContainer = Color(0xFF123A56),
    tertiary = Color(0xFF8E6BC1),
    onTertiary = Color.White,
    tertiaryContainer = ChemAiPalette.Lavender,
    onTertiaryContainer = Color(0xFF3D2A5C),
    background = ChemAiPalette.Surface,
    onBackground = ChemAiPalette.Ink,
    surface = ChemAiPalette.Surface,
    onSurface = ChemAiPalette.Ink,
    surfaceVariant = ChemAiPalette.DoneFill,
    onSurfaceVariant = ChemAiPalette.InkMuted,
    surfaceContainer = ChemAiPalette.DoneFill,
    surfaceContainerLow = ChemAiPalette.SurfaceMuted,
    surfaceContainerHigh = ChemAiPalette.IcyBlue,
    surfaceContainerHighest = ChemAiPalette.Sky,
    outline = ChemAiPalette.Outline,
    outlineVariant = ChemAiPalette.DoneFill,
    error = ChemAiPalette.Danger,
    onError = Color.White,
    errorContainer = ChemAiPalette.DangerSoft,
    onErrorContainer = ChemAiPalette.Danger
)

private val ChemAiDarkColors = darkColorScheme(
    primary = Color(0xFF7FD8C0),
    onPrimary = Color(0xFF06231C),
    primaryContainer = Color(0xFF0E3B30),
    onPrimaryContainer = ChemAiPalette.MintSoft,
    secondary = Color(0xFF8FB8D8),
    onSecondary = Color(0xFF0E2434),
    secondaryContainer = Color(0xFF1C3A50),
    onSecondaryContainer = ChemAiPalette.Sky,
    tertiary = Color(0xFFC3A8E8),
    onTertiary = Color(0xFF2A1C40),
    tertiaryContainer = Color(0xFF3D2A5C),
    onTertiaryContainer = ChemAiPalette.Lavender,
    background = Color(0xFF0F1213),
    onBackground = Color(0xFFE8ECEF),
    surface = Color(0xFF15191A),
    onSurface = Color(0xFFE8ECEF),
    surfaceVariant = Color(0xFF20262A),
    onSurfaceVariant = Color(0xFF9BA3A8),
    outline = Color(0xFF33393C),
    error = Color(0xFFFF8A76),
    onError = Color(0xFF3B0A04),
    errorContainer = Color(0xFF5A1810),
    onErrorContainer = ChemAiPalette.DangerSoft
)

/** Diagonal hero gradient sized to the composable it paints. */
fun heroBrush(sizePx: Float): Brush = Brush.linearGradient(
    colors = ChemAiPalette.HeroGradient,
    start = Offset(0f, sizePx * 0.2f),
    end = Offset(sizePx, sizePx * 0.8f)
)

@Composable
fun ChemAiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) ChemAiDarkColors else ChemAiLightColors,
        typography = ChemAiTypography,
        shapes = ChemAiShapes,
        content = content
    )
}
