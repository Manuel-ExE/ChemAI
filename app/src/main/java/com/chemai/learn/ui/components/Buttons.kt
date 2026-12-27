package com.chemai.learn.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.chemai.learn.ui.theme.ChemAiMetrics

/** Primary call-to-action. 60dp tall, fully rounded, iWill pill style. */
@Composable
fun ChemPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: ImageVector? = null
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(ChemAiMetrics.ButtonPrimaryHeight),
        enabled = enabled,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(ChemAiMetrics.RadiusMd),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = ChemAiMetrics.SpacingXl)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingSm)
        ) {
            if (leadingIcon != null) {
                Icon(leadingIcon, contentDescription = null, modifier = Modifier.size(ChemAiMetrics.Icon))
            }
            Text(text = text, style = androidx.compose.material3.MaterialTheme.typography.titleSmall)
        }
    }
}

/** Secondary action. 52dp tall, outlined. */
@Composable
fun ChemSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: ImageVector? = null
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(ChemAiMetrics.ButtonSecondaryHeight),
        enabled = enabled,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(ChemAiMetrics.RadiusMd),
        colors = ButtonDefaults.outlinedButtonColors(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = ChemAiMetrics.SpacingXl)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingSm)
        ) {
            if (leadingIcon != null) {
                Icon(leadingIcon, contentDescription = null, modifier = Modifier.size(ChemAiMetrics.Icon))
            }
            Text(text = text, style = androidx.compose.material3.MaterialTheme.typography.titleSmall)
        }
    }
}
