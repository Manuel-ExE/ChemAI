package com.chemai.learn.ui.screens.exam

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chemai.learn.chem.content.exam.ExamQuestion
import com.chemai.learn.ui.AppViewModelProvider
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemPill
import com.chemai.learn.ui.components.ChemPrimaryButton
import com.chemai.learn.ui.components.ChemSecondaryButton
import com.chemai.learn.ui.components.ChemTopBar
import com.chemai.learn.ui.components.ResultLine
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.theme.ChemAccents
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette
import kotlinx.coroutines.delay

/**
 * Timed examination simulator. Counts down from the board's time allowance,
 * lets the student move between questions and submits automatically when the
 * time runs out. After submission it shows the score, every answer with its
 * explanation and a route to the preparation dashboard.
 */
@Composable
fun ExamSessionScreen(
    board: String,
    onBack: () -> Unit,
    onOpenPrep: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ExamSessionViewModel = viewModel(
        key = "exam-$board",
        factory = AppViewModelProvider.examSessionFactory(board)
    )
) {
    val questions = viewModel.questions
    val bookmarked by viewModel.bookmarked.collectAsStateWithLifecycle()

    var position by remember { mutableStateOf(0) }
    var finished by remember { mutableStateOf(false) }
    var remaining by remember { mutableStateOf(viewModel.board.durationSeconds) }

    val answers = remember { mutableStateListOf<Int?>().apply { repeat(questions.size) { add(null) } } }

    // Countdown. Submits automatically when the time reaches zero.
    LaunchedEffect(Unit) {
        while (true) {
            delay(1_000)
            if (finished) break
            if (remaining > 0) remaining -= 1
            if (remaining <= 0) {
                finished = true
                viewModel.persist(answers.toList(), viewModel.board.durationSeconds)
                break
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingLg)
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        ChemTopBar(title = "${viewModel.board.label} simulator", onBack = onBack) {
            ChemPill(text = if (finished) "Submitted" else formatClock(remaining))
        }

        if (questions.isEmpty()) {
            ChemCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "No questions available for this board yet.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = ChemAiPalette.InkMuted
                )
            }
            Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
            return@Column
        }

        if (finished) {
            ExamResultSection(
                questions = questions,
                answers = answers.toList(),
                onOpenPrep = onOpenPrep
            )
            Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
            return@Column
        }

        val question = questions[position]
        val chosen = answers[position]
        val isBookmarked = question.id in bookmarked

        Text(
            text = "Question ${position + 1} of ${questions.size}",
            style = MaterialTheme.typography.labelMedium,
            color = ChemAiPalette.InkMuted
        )

        ChemCard(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                ChemPill(text = question.level)
                Spacer(Modifier.width(ChemAiMetrics.SpacingSm))
                Text(
                    text = if (isBookmarked) "★ Saved" else "☆ Save",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (isBookmarked) ChemAiPalette.Success else ChemAiPalette.InkMuted,
                    modifier = Modifier.clickable {
                        viewModel.toggleBookmark(question.id, question.topicId, question.revision)
                    }
                )
            }
            Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
            Text(
                text = question.prompt,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
            Text(
                text = question.topicTitle,
                style = MaterialTheme.typography.bodySmall,
                color = ChemAiPalette.InkMuted
            )
        }

        question.options.forEachIndexed { optionIndex, option ->
            ChemCard(
                modifier = Modifier.fillMaxWidth(),
                accent = if (optionIndex == chosen) ChemAccents.Sky else null,
                onClick = { answers[position] = optionIndex }
            ) {
                Text(
                    text = option,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)) {
            ChemSecondaryButton(
                text = "Previous",
                modifier = Modifier.weight(1f),
                enabled = position > 0,
                onClick = { if (position > 0) position -= 1 }
            )
            ChemSecondaryButton(
                text = "Next",
                modifier = Modifier.weight(1f),
                enabled = position < questions.size - 1,
                onClick = { if (position < questions.size - 1) position += 1 }
            )
        }

        val answeredCount = answers.count { it != null }
        Text(
            text = "$answeredCount of ${questions.size} answered",
            style = MaterialTheme.typography.bodyMedium,
            color = ChemAiPalette.InkMuted
        )
        ChemPrimaryButton(
            text = "Submit paper",
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                finished = true
                viewModel.persist(answers.toList(), viewModel.board.durationSeconds - remaining)
            }
        )

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun ExamResultSection(
    questions: List<ExamQuestion>,
    answers: List<Int?>,
    onOpenPrep: () -> Unit
) {
    val correct = questions.indices.count { answers.getOrNull(it) == questions[it].correctIndex }
    SectionHeader(title = "Result")
    ResultLine(text = "You scored $correct out of ${questions.size}.")

    ChemPrimaryButton(
        text = "Open preparation dashboard",
        modifier = Modifier.fillMaxWidth(),
        onClick = onOpenPrep
    )

    SectionHeader(title = "Answer review")
    questions.forEachIndexed { index, question ->
        val chosen = answers.getOrNull(index)
        val isCorrect = chosen == question.correctIndex
        ChemCard(
            modifier = Modifier.fillMaxWidth(),
            accent = if (isCorrect) ChemAccents.Sage else ChemAccents.Coral
        ) {
            Text(
                text = "${index + 1}. ${question.prompt}",
                style = MaterialTheme.typography.titleSmall,
                color = ChemAiPalette.Ink
            )
            Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
            Text(
                text = "Correct answer: " + question.options.getOrNull(question.correctIndex).orEmpty(),
                style = MaterialTheme.typography.bodyMedium,
                color = ChemAiPalette.Success
            )
            if (!isCorrect) {
                Text(
                    text = "Your answer: " + (chosen?.let { question.options.getOrNull(it) } ?: "not answered"),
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
        }
    }
}

private fun formatClock(totalSeconds: Int): String {
    val safe = totalSeconds.coerceAtLeast(0)
    val minutes = safe / 60
    val seconds = safe % 60
    return "%02d:%02d".format(minutes, seconds)
}
