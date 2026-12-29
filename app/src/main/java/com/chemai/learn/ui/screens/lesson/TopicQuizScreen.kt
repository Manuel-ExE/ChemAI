package com.chemai.learn.ui.screens.lesson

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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chemai.learn.R
import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import com.chemai.learn.domain.quiz.QuizOutcome
import com.chemai.learn.domain.quiz.QuizScorer
import com.chemai.learn.ui.AppViewModelProvider
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemPrimaryButton
import com.chemai.learn.ui.components.ChemSecondaryButton
import com.chemai.learn.ui.components.ChemTopBar
import com.chemai.learn.ui.components.ResultLine
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.theme.ChemAccents
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * A short topic quiz with immediate feedback, a detailed explanation for each
 * answer and the option to retry only the questions that were answered wrong.
 * Scoring is delegated to the pure QuizScorer.
 */
@Composable
fun TopicQuizScreen(
    topicId: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TopicQuizViewModel = viewModel(
        key = "quiz-$topicId",
        factory = AppViewModelProvider.quizFactory(topicId)
    )
) {
    val questions = viewModel.questions
    val topicTitle = CurriculumCatalog.resolveTopic(topicId)?.title.orEmpty()

    // The question indices active in the current round (all, then only wrong ones).
    var working by remember { mutableStateOf(questions.indices.toList()) }
    var position by remember { mutableStateOf(0) }
    var finished by remember { mutableStateOf(false) }
    var outcome by remember { mutableStateOf<QuizOutcome?>(null) }

    // One answer slot per active question; recreated whenever the round changes.
    val answers = remember(working) {
        mutableStateListOf<Int?>().apply { repeat(working.size) { add(null) } }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingLg)
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        ChemTopBar(title = stringResource(R.string.quiz_title, topicTitle), onBack = onBack)

        if (questions.isEmpty()) {
            ChemCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.quiz_empty),
                    style = MaterialTheme.typography.bodyLarge,
                    color = ChemAiPalette.InkMuted
                )
            }
            Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
            return@Column
        }

        if (finished) {
            val result = outcome
            SectionHeader(title = stringResource(R.string.quiz_complete))
            ResultLine(
                text = stringResource(
                    R.string.quiz_score,
                    result?.correct ?: 0,
                    result?.total ?: 0
                )
            )
            val wrong = result?.incorrectIndices().orEmpty()
            if (wrong.isEmpty()) {
                Text(
                    text = stringResource(R.string.quiz_all_correct),
                    style = MaterialTheme.typography.titleSmall,
                    color = ChemAiPalette.Success
                )
            } else {
                Text(
                    text = stringResource(R.string.quiz_review_wrong),
                    style = MaterialTheme.typography.bodyMedium,
                    color = ChemAiPalette.InkMuted
                )
                ChemPrimaryButton(
                    text = stringResource(R.string.quiz_retry_incorrect, wrong.size),
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        working = wrong.map { working[it] }
                        position = 0
                        finished = false
                        outcome = null
                    }
                )
            }
            ChemSecondaryButton(
                text = stringResource(R.string.quiz_retry_all),
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    working = questions.indices.toList()
                    position = 0
                    finished = false
                    outcome = null
                }
            )
            Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
            return@Column
        }

        val questionIndex = working[position]
        val question = questions[questionIndex]
        val chosen = answers[position]
        val answered = chosen != null

        Text(
            text = stringResource(R.string.quiz_progress, position + 1, working.size),
            style = MaterialTheme.typography.labelMedium,
            color = ChemAiPalette.InkMuted
        )

        ChemCard(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = question.prompt,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        question.options.forEachIndexed { optionIndex, option ->
            val isCorrect = optionIndex == question.correctIndex
            val isChosen = optionIndex == chosen
            ChemCard(
                modifier = Modifier.fillMaxWidth(),
                accent = when {
                    !answered -> null
                    isCorrect -> ChemAccents.Sage
                    isChosen -> ChemAccents.Coral
                    else -> null
                },
                onClick = { if (!answered) answers[position] = optionIndex }
            ) {
                Text(
                    text = option,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        if (answered) {
            val correct = chosen == question.correctIndex
            Text(
                text = stringResource(
                    if (correct) R.string.quiz_correct else R.string.quiz_incorrect
                ),
                style = MaterialTheme.typography.titleSmall,
                color = if (correct) ChemAiPalette.Success else ChemAiPalette.Danger
            )
            ChemCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = question.explanation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ChemAiPalette.InkMuted
                )
            }
            ChemPrimaryButton(
                text = stringResource(
                    if (position < working.size - 1) R.string.quiz_next else R.string.quiz_finish
                ),
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    if (position < working.size - 1) {
                        position += 1
                    } else {
                        val selected = answers.toList()
                        val correctIndices = working.map { questions[it].correctIndex }
                        val result = QuizScorer.score(selected, correctIndices)
                        outcome = result
                        finished = true
                        viewModel.recordResult(result.correct, result.total)
                    }
                }
            )
        }

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}
