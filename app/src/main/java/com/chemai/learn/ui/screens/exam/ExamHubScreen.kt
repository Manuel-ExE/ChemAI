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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.chemai.learn.chem.content.exam.ExamQuestionBank
import com.chemai.learn.domain.exam.ExamBoard
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemPill
import com.chemai.learn.ui.components.ChemTopBar
import com.chemai.learn.ui.components.InfoBanner
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.theme.ChemAccents
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Examination hub: choose a board (JAMB / WAEC / NECO) and start a timed
 * simulator, or open the preparation dashboard, revision lists and the
 * topic-based / targeted practice hub. Entirely offline.
 */
@Composable
fun ExamHubScreen(
    onBack: () -> Unit,
    onStartExam: (String) -> Unit,
    onOpenPrep: () -> Unit,
    onOpenRevision: () -> Unit,
    onOpenPractice: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingLg)
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        ChemTopBar(title = "Examination preparation", onBack = onBack)

        Text(
            text = "Practise under real examination conditions with objective papers drawn " +
                "from the whole SS1–SS3 syllabus. ${ExamQuestionBank.size} questions available.",
            style = MaterialTheme.typography.bodyLarge,
            color = ChemAiPalette.InkMuted
        )

        SectionHeader(title = "Start a timed paper")
        ExamBoard.entries.forEach { board ->
            val pool = ExamQuestionBank.forBoard(board).size
            ChemCard(
                modifier = Modifier.fillMaxWidth(),
                accent = ChemAccents.Lavender,
                onClick = { onStartExam(board.name) }
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            text = "${board.label} simulator",
                            style = MaterialTheme.typography.titleMedium,
                            color = ChemAiPalette.Ink
                        )
                        Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
                        Text(
                            text = "${board.objectiveCount} objective questions · " +
                                "${board.durationMinutes} minutes · " +
                                board.levels.joinToString(", ") + " scope",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ChemAiPalette.InkMuted
                        )
                        Text(
                            text = "$pool questions in the bank for this board",
                            style = MaterialTheme.typography.bodySmall,
                            color = ChemAiPalette.InkMuted
                        )
                    }
                    ChemPill(text = board.label)
                }
            }
        }

        SectionHeader(title = "Preparation tools")
        ChemCard(
            modifier = Modifier.fillMaxWidth(),
            accent = ChemAccents.Mint,
            onClick = onOpenPrep
        ) {
            Text(
                text = "Examination preparation dashboard",
                style = MaterialTheme.typography.titleMedium,
                color = ChemAiPalette.Ink
            )
            Text(
                text = "Readiness score, accuracy by class and your weakest topics.",
                style = MaterialTheme.typography.bodyMedium,
                color = ChemAiPalette.InkMuted
            )
        }
        ChemCard(
            modifier = Modifier.fillMaxWidth(),
            accent = ChemAccents.Coral,
            onClick = onOpenPractice
        ) {
            Text(
                text = "Topic-based & targeted practice",
                style = MaterialTheme.typography.titleMedium,
                color = ChemAiPalette.Ink
            )
            Text(
                text = "Drill a single topic, or focus on the areas you get wrong.",
                style = MaterialTheme.typography.bodyMedium,
                color = ChemAiPalette.InkMuted
            )
        }
        ChemCard(
            modifier = Modifier.fillMaxWidth(),
            accent = ChemAccents.Sky,
            onClick = onOpenRevision
        ) {
            Text(
                text = "Incorrect-answer revision & bookmarks",
                style = MaterialTheme.typography.titleMedium,
                color = ChemAiPalette.Ink
            )
            Text(
                text = "Revisit every question you got wrong or bookmarked.",
                style = MaterialTheme.typography.bodyMedium,
                color = ChemAiPalette.InkMuted
            )
        }

        InfoBanner(title = "All examination content works offline and needs no account.")

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}
