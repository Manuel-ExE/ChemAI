package com.chemai.learn.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Consistent screen shell: a title, an optional subtitle and a content slot.
 * Used by the not-yet-implemented tabs so the navigation has real destinations.
 */
@Composable
fun SectionScaffold(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingLg)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingXs)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyLarge,
                color = ChemAiPalette.InkMuted
            )
        }
        content()
    }
}
