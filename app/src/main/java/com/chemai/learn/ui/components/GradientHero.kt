package com.chemai.learn.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Rounded hero panel painted with the signature mint → icy-blue → sky gradient.
 * Used for the home greeting and other "feature" headers.
 */
@Composable
fun GradientHero(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(ChemAiMetrics.CardRadius))
            .background(Brush.linearGradient(ChemAiPalette.HeroGradient))
    ) {
        Column(content = content)
    }
}
