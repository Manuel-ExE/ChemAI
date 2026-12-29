package com.chemai.learn.ui.screens.revision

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
import com.chemai.learn.chem.content.exam.ExamQuestion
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
 * Incorrect-answer revision and bookmarks. Lists every question the student
 * answered incorrectly and every question they saved, each with the correct
 * answer and its explanation so it can be revised offline.
 */
@Composable
fun RevisionScreen(
    onBack: () -> Unit,
    onOpenTopic: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RevisionViewModel = viewModel(factory = AppViewModelProvider.Factory)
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
        ChemTopBar(
            title = "Revision",
            onBack = onBack,
            trailing = {
                ChemPill(text = "${state.wrongAnswers.size + state.bookmarks.size}")
            }
        )

        if (state.wrongAnswers.isEmpty() && state.bookmarks.isEmpty()) {
            InfoBanner(
                title = "Nothing to revise yet",
                body = "Answer a quiz or a timed paper and any question you get wrong " +
                    "will appear here. Tap ☆ Save on any question to bookmark it."
            )
            Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
            return@Column
        }

        if (state.wrongAnswers.isNotEmpty()) {
            SectionHeader(
                title = "Incorrect answers",
                trailing = {
                    ChemSecondaryButton(
                        text = "Clear all",
                        onClick = { viewModel.clearWrongAnswers() }
                    )
                }
            )
            state.wrongAnswers.forEach { item ->
                QuestionReviewCard(
                    question = item.question,
                    chosenIndex = item.chosenIndex,
                    onOpenTopic = { onOpenTopic(item.question.topicId) },
                    onRemove = { viewModel.removeWrong(item.wrongId) },
                    removeLabel = "Mark revised"
                )
            }
        }

        if (state.bookmarks.isNotEmpty()) {
            SectionHeader(title = "Bookmarks")
            state.bookmarks.forEach { question ->
                QuestionReviewCard(
                    question = question,
                    chosenIndex = null,
                    onOpenTopic = { onOpenTopic(question.topicId) },
                    onRemove = { viewModel.removeBookmark(question.id) },
                    removeLabel = "Remove bookmark"
                )
            }
        }

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun QuestionReviewCard(
    question: ExamQuestion,
    chosenIndex: Int?,
    onOpenTopic: () -> Unit,
    onRemove: () -> Unit,
    removeLabel: String
) {
    ChemCard(
        modifier = Modifier.fillMaxWidth(),
        accent = if (chosenIndex == null) ChemAccents.Sky else ChemAccents.Coral
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            ChemPill(text = question.level)
            Spacer(Modifier.weight(1f))
            Text(
                text = question.topicTitle,
                style = MaterialTheme.typography.bodySmall,
                color = ChemAiPalette.InkMuted
            )
        }
        Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
        Text(
            text = question.prompt,
            style = MaterialTheme.typography.titleSmall,
            color = ChemAiPalette.Ink
        )
        Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
        Text(
            text = "Correct answer: " +
                question.options.getOrNull(question.correctIndex).orEmpty(),
            style = MaterialTheme.typography.bodyMedium,
            color = ChemAiPalette.Success
        )
        if (chosenIndex != null && chosenIndex >= 0) {
            Text(
                text = "Your answer: " +
                    (question.options.getOrNull(chosenIndex) ?: "not answered"),
                style = MaterialTheme.typography.bodyMedium,
                color = ChemAiPalette.Danger
            )
        }
        Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
        Text(
            text = question.explanation,
            style = MaterialTheme.typography.bodyMedium,
            color = ChemAiPalette.InkMuted
        )
        Spacer(Modifier.height(ChemAiMetrics.SpacingMd))
        Row(horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)) {
            ChemSecondaryButton(
                text = "Open lesson",
                modifier = Modifier.weight(1f),
                onClick = onOpenTopic
            )
            ChemSecondaryButton(
                text = removeLabel,
                modifier = Modifier.weight(1f),
                onClick = onRemove
            )
        }
    }
}
