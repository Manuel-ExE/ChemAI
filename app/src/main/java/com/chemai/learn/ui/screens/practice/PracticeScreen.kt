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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.chemai.learn.R
import com.chemai.learn.chem.content.ChemistryContent
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemPill
import com.chemai.learn.ui.components.ChemPrimaryButton
import com.chemai.learn.ui.components.ChemSecondaryButton
import com.chemai.learn.ui.components.ChemSegmentedTabs
import com.chemai.learn.ui.components.ResultLine
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Offline practice: a scored multiple-choice quiz and a flashcard deck, both
 * built from the question bank and cards ported from the original ChemAI app.
 */
@Composable
fun PracticeScreen(modifier: Modifier = Modifier) {
    var tab by rememberSaveable { mutableStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingLg)
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))

        Column(verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingXs)) {
            Text(
                text = stringResource(R.string.practice_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = stringResource(R.string.practice_subtitle),
                style = MaterialTheme.typography.bodyLarge,
                color = ChemAiPalette.InkMuted
            )
        }

        ChemSegmentedTabs(
            options = listOf(
                stringResource(R.string.practice_tab_quiz),
                stringResource(R.string.practice_tab_flashcards)
            ),
            selectedIndex = tab,
            onSelect = { tab = it }
        )

        if (tab == 0) QuizSection() else FlashcardSection()

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun QuizSection() {
    val questions = ChemistryContent.quizBank
    var index by rememberSaveable { mutableStateOf(0) }
    var selected by rememberSaveable { mutableStateOf(-1) }
    var score by rememberSaveable { mutableStateOf(0) }
    var finished by rememberSaveable { mutableStateOf(false) }

    if (finished) {
        SectionHeader(title = stringResource(R.string.practice_quiz_complete, score, questions.size))
        ResultLine(text = "$score / ${questions.size}")
        ChemSecondaryButton(
            text = stringResource(R.string.practice_quiz_restart),
            onClick = {
                index = 0
                selected = -1
                score = 0
                finished = false
            }
        )
        return
    }

    val question = questions[index]
    Text(
        text = stringResource(R.string.practice_quiz_progress, index + 1, questions.size),
        style = MaterialTheme.typography.labelMedium,
        color = ChemAiPalette.InkMuted
    )
    Text(
        text = stringResource(R.string.practice_quiz_score, score),
        style = MaterialTheme.typography.labelMedium,
        color = ChemAiPalette.Success
    )

    ChemCard(modifier = Modifier.fillMaxWidth()) {
        ChemPill(text = question.topic)
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        Text(
            text = question.question,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }

    question.options.forEachIndexed { optionIndex, option ->
        val answered = selected != -1
        val isCorrect = optionIndex == question.correctIndex
        val isChosen = optionIndex == selected
        ChemCard(
            modifier = Modifier.fillMaxWidth(),
            accent = when {
                !answered -> null
                isCorrect -> com.chemai.learn.ui.theme.ChemAccents.Sage
                isChosen -> com.chemai.learn.ui.theme.ChemAccents.Coral
                else -> null
            },
            onClick = {
                if (!answered) {
                    selected = optionIndex
                    if (isCorrect) score += 1
                }
            }
        ) {
            Text(
                text = option,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }

    if (selected != -1) {
        val correct = selected == question.correctIndex
        Text(
            text = if (correct) {
                stringResource(R.string.practice_quiz_correct)
            } else {
                stringResource(R.string.practice_quiz_incorrect)
            },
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
            text = stringResource(R.string.practice_quiz_next),
            onClick = {
                if (index < questions.size - 1) {
                    index += 1
                    selected = -1
                } else {
                    finished = true
                }
            }
        )
    }
}

@Composable
private fun FlashcardSection() {
    val cards = ChemistryContent.flashcards
    var cardIndex by rememberSaveable { mutableStateOf(0) }
    var revealed by rememberSaveable { mutableStateOf(false) }

    val card = cards[cardIndex]
    Text(
        text = stringResource(R.string.practice_flashcard_tap),
        style = MaterialTheme.typography.bodySmall,
        color = ChemAiPalette.InkMuted
    )

    ChemCard(
        modifier = Modifier.fillMaxWidth(),
        onClick = { revealed = !revealed }
    ) {
        Text(
            text = "Q. ${card.question}",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        if (revealed) {
            Spacer(Modifier.height(ChemAiMetrics.SpacingMd))
            Text(
                text = "A. ${card.answer}",
                style = MaterialTheme.typography.bodyLarge,
                color = ChemAiPalette.Success
            )
        }
    }

    Row(horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)) {
        ChemSecondaryButton(
            text = stringResource(R.string.practice_flashcard_prev),
            modifier = Modifier.weight(1f),
            enabled = cardIndex > 0,
            onClick = {
                if (cardIndex > 0) {
                    cardIndex -= 1
                    revealed = false
                }
            }
        )
        ChemSecondaryButton(
            text = stringResource(R.string.practice_flashcard_next),
            modifier = Modifier.weight(1f),
            enabled = cardIndex < cards.size - 1,
            onClick = {
                if (cardIndex < cards.size - 1) {
                    cardIndex += 1
                    revealed = false
                }
            }
        )
    }
}
