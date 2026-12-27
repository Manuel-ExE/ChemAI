package com.chemai.learn.ui.screens.progress

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chemai.learn.R
import com.chemai.learn.ui.AppViewModelProvider
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.InfoBanner
import com.chemai.learn.ui.components.ProgressRing
import com.chemai.learn.ui.theme.ChemAccents
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/** Milestone used to draw the session ring. A defined UI target, not study data. */
private const val SESSION_MILESTONE = 10

/**
 * Progress section. Shows real numbers read from the offline Room store
 * (recorded study sessions). Richer analytics — mastery, streaks and
 * recommendations — are planned for a later stage.
 */
@Composable
fun ProgressScreen(
    modifier: Modifier = Modifier,
    viewModel: ProgressViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val sessionCount by viewModel.sessionCount.collectAsStateWithLifecycle()
    val totalMillis by viewModel.totalDurationMillis.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingLg)
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))

        Text(
            text = stringResource(R.string.progress_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = stringResource(R.string.progress_subtitle),
            style = MaterialTheme.typography.bodyLarge,
            color = ChemAiPalette.InkMuted
        )

        ChemCard(modifier = Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingXl)
            ) {
                ProgressRing(
                    progress = sessionCount / SESSION_MILESTONE.toFloat(),
                    accent = ChemAccents.Mint
                )
                Column(verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingXs)) {
                    Text(
                        text = stringResource(R.string.progress_sessions_label),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = sessionCount.toString(),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = stringResource(R.string.progress_study_time_label, formatDuration(totalMillis)),
                        style = MaterialTheme.typography.bodyMedium,
                        color = ChemAiPalette.InkMuted
                    )
                }
            }
        }

        InfoBanner(
            title = stringResource(R.string.planned_stage),
            body = stringResource(R.string.progress_planned_body)
        )

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

private fun formatDuration(millis: Long): String {
    val totalMinutes = millis / 60_000
    val hours = totalMinutes / 60
    val minutes = totalMinutes % 60
    return if (hours > 0) "${hours}h ${minutes}m" else "${minutes}m"
}
