package com.chemai.learn.ui.screens.practice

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
import com.chemai.learn.chem.content.curriculum.ChemTopic
import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import com.chemai.learn.ui.AppViewModelProvider
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemPill
import com.chemai.learn.ui.components.ChemSecondaryButton
import com.chemai.learn.ui.components.ChemTopBar
import com.chemai.learn.ui.components.InfoBanner
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.theme.ChemAccents
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Topic-based and targeted practice hub. "Targeted" surfaces the topics the
 * student is weakest at (from their recorded quizzes) so those can be drilled
 * directly; "by topic" lets any syllabus topic be practised on its own. Also
 * links into the revision lists and the timed simulator.
 */
@Composable
fun PracticeHubScreen(
    onBack: () -> Unit,
    onOpenTopic: (String) -> Unit,
    onOpenRevision: () -> Unit,
    onOpenExam: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PracticeHubViewModel = viewModel(factory = AppViewModelProvider.Factory)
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
        ChemTopBar(title = "Practice hub", onBack = onBack)

        Text(
            text = "Drill a single topic, or focus on the areas you get wrong.",
            style = MaterialTheme.typography.bodyLarge,
            color = ChemAiPalette.InkMuted
        )

        SectionHeader(title = "Targeted practice")
        if (state.weakTopics.isEmpty()) {
            InfoBanner(
                title = "Nothing weak yet",
                body = "Answer a few quizzes and the topics you score lowest in will " +
                    "be listed here for focused practice."
            )
        } else {
            state.weakTopics.forEach { topic ->
                ChemCard(
                    modifier = Modifier.fillMaxWidth(),
                    accent = ChemAccents.Coral,
                    onClick = { onOpenTopic(topic.id) }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                text = topic.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = ChemAiPalette.Ink
                            )
                            Text(
                                text = "${topic.level} · ${topic.term}",
                                style = MaterialTheme.typography.bodySmall,
                                color = ChemAiPalette.InkMuted
                            )
                        }
                        ChemPill(text = "Drill")
                    }
                }
            }
        }

        SectionHeader(title = "Revise & simulate")
        ChemCard(
            modifier = Modifier.fillMaxWidth(),
            accent = ChemAccents.Sky,
            onClick = onOpenRevision
        ) {
            Text(
                text = "Incorrect answers & bookmarks (${state.wrongCount + state.bookmarkCount})",
                style = MaterialTheme.typography.titleSmall,
                color = ChemAiPalette.Ink
            )
            Text(
                text = "Revisit every question you got wrong or saved.",
                style = MaterialTheme.typography.bodyMedium,
                color = ChemAiPalette.InkMuted
            )
        }
        ChemSecondaryButton(
            text = "Open examination simulator",
            modifier = Modifier.fillMaxWidth(),
            onClick = onOpenExam
        )

        val byLevel = CurriculumCatalog.topics.groupBy { it.level }
        byLevel.keys.sorted().forEach { level ->
            val topics = byLevel.getValue(level)
            SectionHeader(title = "$level topics", trailing = { ChemPill(text = "${topics.size}") })
            topics.forEach { topic -> TopicPracticeRow(topic = topic, onClick = { onOpenTopic(topic.id) }) }
        }

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun TopicPracticeRow(topic: ChemTopic, onClick: () -> Unit) {
    ChemCard(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = topic.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = ChemAiPalette.Ink
                )
                Text(
                    text = topic.term,
                    style = MaterialTheme.typography.bodySmall,
                    color = ChemAiPalette.InkMuted
                )
            }
            ChemPill(text = "Quiz")
        }
    }
}
