package com.chemai.learn.ui.screens.exam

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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chemai.learn.domain.exam.ExamBoard
import com.chemai.learn.data.local.ExamAttemptEntity
import com.chemai.learn.ui.AppViewModelProvider
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemPrimaryButton
import com.chemai.learn.ui.components.ChemPill
import com.chemai.learn.ui.components.ChemSecondaryButton
import com.chemai.learn.ui.components.ChemTopBar
import com.chemai.learn.ui.components.InfoBanner
import com.chemai.learn.ui.components.ProgressRing
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.theme.ChemAccents
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Examination preparation dashboard. Surfaces the readiness score, accuracy by
 * class level, syllabus coverage and the weakest topics drawn from every
 * recorded attempt in the offline store, together with the most recent papers.
 */
@Composable
fun ExamPrepScreen(
    onBack: () -> Unit,
    onOpenExam: () -> Unit,
    onOpenRevision: () -> Unit,
    onOpenPractical: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ExamPrepViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingLg)
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        ChemTopBar(title = "Preparation dashboard", onBack = onBack)

        // Readiness overview.
        ChemCard(modifier = Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingXl)
            ) {
                ProgressRing(progress = state.readiness.toFloat(), accent = ChemAccents.Mint)
                Column(verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingXs)) {
                    Text(
                        text = "Estimated readiness",
                        style = MaterialTheme.typography.labelMedium,
                        color = ChemAiPalette.InkMuted
                    )
                    Text(
                        text = "${(state.readiness * 100).toInt()}% · ${state.readinessLabel}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${state.questionsAnswered} questions answered across " +
                            "${state.attempts} attempts",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ChemAiPalette.InkMuted
                    )
                }
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)) {
            MetricCard(
                label = "Accuracy",
                value = "${(state.accuracy * 100).toInt()}%",
                modifier = Modifier.weight(1f)
            )
            MetricCard(
                label = "Coverage",
                value = "${(state.coverage * 100).toInt()}%",
                modifier = Modifier.weight(1f)
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)) {
            MetricCard(
                label = "Bookmarked",
                value = state.bookmarkCount.toString(),
                modifier = Modifier.weight(1f)
            )
            MetricCard(
                label = "To revise",
                value = state.wrongCount.toString(),
                modifier = Modifier.weight(1f)
            )
        }

        if (state.byLevel.isNotEmpty()) {
            SectionHeader(title = "Accuracy by class")
            state.byLevel.forEach { level ->
                ChemCard(modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = level.level,
                            style = MaterialTheme.typography.titleSmall,
                            color = ChemAiPalette.Ink,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "${(level.accuracy * 100).toInt()}% " +
                                "(${level.correct}/${level.total})",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ChemAiPalette.InkMuted
                        )
                    }
                }
            }
        }

        if (state.weakest.isNotEmpty()) {
            SectionHeader(title = "Areas to strengthen")
            state.weakest.forEach { topic ->
                ChemCard(modifier = Modifier.fillMaxWidth(), accent = ChemAccents.Coral) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = topic.label,
                            style = MaterialTheme.typography.titleSmall,
                            color = ChemAiPalette.Ink,
                            modifier = Modifier.weight(1f)
                        )
                        ChemPill(text = "${(topic.accuracy * 100).toInt()}%")
                    }
                }
            }
        }

        if (state.recentExams.isNotEmpty()) {
            SectionHeader(title = "Recent papers")
            state.recentExams.forEach { attempt -> RecentExamRow(attempt) }
        }

        SectionHeader(title = "Prepare")
        ChemPrimaryButton(
            text = "Start a timed paper",
            modifier = Modifier.fillMaxWidth(),
            onClick = onOpenExam
        )
        ChemSecondaryButton(
            text = "Revise wrong answers & bookmarks",
            modifier = Modifier.fillMaxWidth(),
            onClick = onOpenRevision
        )
        ChemSecondaryButton(
            text = "Practical chemistry",
            modifier = Modifier.fillMaxWidth(),
            onClick = onOpenPractical
        )

        if (state.attempts == 0) {
            InfoBanner(
                title = "No results yet",
                body = "Complete a lesson quiz or a timed paper and your readiness " +
                    "score, coverage and weak topics will appear here."
            )
        }

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun MetricCard(label: String, value: String, modifier: Modifier = Modifier) {
    ChemCard(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = ChemAiPalette.InkMuted
        )
        Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall,
            color = ChemAiPalette.Ink
        )
    }
}

@Composable
private fun RecentExamRow(attempt: ExamAttemptEntity) {
    val board = ExamBoard.fromKey(attempt.board)
    ChemCard(modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = "${board.label} paper",
                    style = MaterialTheme.typography.titleSmall,
                    color = ChemAiPalette.Ink
                )
                Text(
                    text = "${formatDuration(attempt.durationSeconds)} used",
                    style = MaterialTheme.typography.bodySmall,
                    color = ChemAiPalette.InkMuted
                )
            }
            ChemPill(text = "${attempt.correct}/${attempt.total}")
        }
    }
}

private fun formatDuration(totalSeconds: Int): String {
    val safe = totalSeconds.coerceAtLeast(0)
    val minutes = safe / 60
    val seconds = safe % 60
    return "$minutes m $seconds s"
}
