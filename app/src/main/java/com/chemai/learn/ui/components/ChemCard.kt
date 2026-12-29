package com.chemai.learn.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.chemai.learn.ui.theme.ChemAccent
import com.chemai.learn.ui.theme.ChemAiMetrics

/**
 * Standard rounded content card. Pass [accent] for a pastel tint (quick-access
 * cards) or leave null for a neutral surface (content cards).
 */
@Composable
fun ChemCard(
    modifier: Modifier = Modifier,
    accent: ChemAccent? = null,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val container = accent?.accentSoft ?: MaterialTheme.colorScheme.surfaceContainerLow
    Surface(
        modifier = modifier.then(
            if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
        ),
        shape = MaterialTheme.shapes.large,
        color = container,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(ChemAiMetrics.SpacingLg),
            content = content
        )
    }
}
