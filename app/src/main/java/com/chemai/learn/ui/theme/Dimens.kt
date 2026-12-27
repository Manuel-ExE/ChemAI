package com.chemai.learn.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/*
 * Spacing / radius / size tokens extracted from the iWill design reference.
 * Keeping them centralised makes the whole app consistent and easy to retune.
 */
object ChemAiMetrics {
    // spacing scale
    val SpacingXs = 4.dp
    val SpacingSm = 8.dp
    val SpacingMd = 12.dp
    val SpacingLg = 16.dp
    val SpacingXl = 24.dp
    val SpacingXxl = 32.dp
    val SpacingXxxl = 48.dp

    // radii
    val RadiusSm = 12.dp
    val RadiusMd = 20.dp
    val RadiusLg = 28.dp
    val RadiusPill = 999.dp
    val TabRadius = 38.dp
    val CardRadius = 30.dp
    val Fillet = 14.dp

    // sizes
    val Touch = 44.dp
    val ButtonPrimaryHeight = 60.dp
    val ButtonSecondaryHeight = 52.dp
    val Icon = 22.dp
    val IconDisc = 40.dp
    val NavHeight = 72.dp
    val ScreenGutter = 22.dp
}

val ChemAiShapes = Shapes(
    extraSmall = RoundedCornerShape(ChemAiMetrics.RadiusSm),
    small = RoundedCornerShape(ChemAiMetrics.RadiusSm),
    medium = RoundedCornerShape(ChemAiMetrics.RadiusMd),
    large = RoundedCornerShape(ChemAiMetrics.RadiusLg),
    extraLarge = RoundedCornerShape(ChemAiMetrics.CardRadius)
)
