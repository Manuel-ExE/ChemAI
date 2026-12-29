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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chemai.learn.R
import com.chemai.learn.chem.content.curriculum.ChemTopic
import com.chemai.learn.chem.content.curriculum.WorkedExample
import com.chemai.learn.ui.AppViewModelProvider
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemPill
import com.chemai.learn.ui.components.ChemPrimaryButton
import com.chemai.learn.ui.components.ChemSecondaryButton
import com.chemai.learn.ui.components.ChemTopBar
import com.chemai.learn.ui.components.KeyValueRow
import com.chemai.learn.ui.components.ResultLine
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.theme.ChemAccents
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * A full lesson page: introduction, detailed explanation, definitions, formulas,
 * step-by-step worked examples, misconceptions, exam tips, practice and a
 * summary — plus prerequisite links and a diagnostic. Entirely offline.
 */
@Composable
fun LessonScreen(
    topicId: String,
    onBack: () -> Unit,
    onOpenLesson: (String) -> Unit,
    onStartQuiz: (String) -> Unit,
    onOpenReview: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LessonViewModel = viewModel(
        key = topicId,
        factory = AppViewModelProvider.lessonFactory(topicId)
    )
) {
    val lesson = viewModel.lesson
    val completed by viewModel.completed.collectAsStateWithLifecycle()
    val mastery by viewModel.mastery.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingLg)
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        ChemTopBar(title = lesson?.topic?.title ?: stringResource(R.string.lesson_not_found), onBack = onBack) {
            mastery?.let { ChemPill(text = it.label) }
        }

        if (lesson == null) {
            ChemCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.lesson_not_found),
                    style = MaterialTheme.typography.bodyLarge,
                    color = ChemAiPalette.InkMuted
                )
            }
            Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
            return@Column
        }

        // Prerequisites — foundational concepts to revisit first.
        if (lesson.prerequisites.isNotEmpty()) {
            SectionHeader(title = stringResource(R.string.lesson_prerequisites))
            Text(
                text = stringResource(R.string.lesson_prereq_hint),
                style = MaterialTheme.typography.bodyMedium,
                color = ChemAiPalette.InkMuted
            )
            lesson.prerequisites.forEach { prereq ->
                PrerequisiteRow(prereq = prereq, onOpen = { onOpenLesson(prereq.id) })
            }
        }

        // Learning objectives.
        SectionHeader(title = stringResource(R.string.lesson_objectives))
        BulletCard(lesson.objectives)

        // Subtopics covered by this lesson.
        if (lesson.subtopics.isNotEmpty()) {
            SectionHeader(title = stringResource(R.string.lesson_subtopics))
            BulletCard(lesson.subtopics)
        }

        // Introduction.
        SectionHeader(title = stringResource(R.string.lesson_introduction))
        BodyCard(lesson.introduction)

        // Detailed explanation.
        SectionHeader(title = stringResource(R.string.lesson_explanation))
        BodyCard(lesson.detailedExplanation)

        // Definitions.
        if (lesson.definitions.isNotEmpty()) {
            SectionHeader(title = stringResource(R.string.lesson_definitions))
            ChemCard(modifier = Modifier.fillMaxWidth()) {
                lesson.definitions.forEach { (term, meaning) ->
                    KeyValueRow(label = term, value = meaning)
                }
            }
        }

        // Formulas.
        if (lesson.formulas.isNotEmpty()) {
            SectionHeader(title = stringResource(R.string.lesson_formulas))
            lesson.formulas.forEach { (name, formula) ->
                ResultLine(text = "$name: $formula")
            }
        }

        // Worked examples.
        if (lesson.workedExamples.isNotEmpty()) {
            SectionHeader(title = stringResource(R.string.lesson_examples))
            lesson.workedExamples.forEach { WorkedExampleCard(it) }
        }

        // Misconceptions.
        if (lesson.misconceptions.isNotEmpty()) {
            SectionHeader(title = stringResource(R.string.lesson_misconceptions))
            BulletCard(lesson.misconceptions)
        }

        // Exam tips.
        if (lesson.examTips.isNotEmpty()) {
            SectionHeader(title = stringResource(R.string.lesson_exam_tips))
            BulletCard(lesson.examTips)
        }

        // Practice / active recall.
        SectionHeader(title = stringResource(R.string.lesson_practice))
        Text(
            text = stringResource(R.string.lesson_practice_count, lesson.practice.size),
            style = MaterialTheme.typography.bodyMedium,
            color = ChemAiPalette.InkMuted
        )
        ChemPrimaryButton(
            text = stringResource(R.string.lesson_start_quiz),
            modifier = Modifier.fillMaxWidth(),
            onClick = { onStartQuiz(viewModel.topic?.id ?: topicId) }
        )

        // Summary.
        SectionHeader(title = stringResource(R.string.lesson_summary))
        BodyCard(lesson.summary)

        // Actions: complete + flashcards.
        ChemPrimaryButton(
            text = if (completed) {
                stringResource(R.string.lesson_completed)
            } else {
                stringResource(R.string.lesson_mark_complete)
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !completed,
            onClick = { viewModel.markCompleted() }
        )
        ChemSecondaryButton(
            text = stringResource(R.string.lesson_review_flashcards),
            modifier = Modifier.fillMaxWidth(),
            onClick = onOpenReview
        )

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun PrerequisiteRow(prereq: ChemTopic, onOpen: () -> Unit) {
    ChemCard(
        modifier = Modifier.fillMaxWidth(),
        accent = ChemAccents.Sky,
        onClick = onOpen
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = prereq.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = ChemAiPalette.Ink
                )
                if (prereq.objectives.isNotEmpty()) {
                    Text(
                        text = prereq.objectives.first(),
                        style = MaterialTheme.typography.bodySmall,
                        color = ChemAiPalette.InkMuted
                    )
                }
            }
            ChemPill(text = stringResource(R.string.lesson_review))
        }
    }
}

@Composable
private fun BodyCard(text: String) {
    ChemCard(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun BulletCard(items: List<String>) {
    ChemCard(modifier = Modifier.fillMaxWidth()) {
        items.forEach { item ->
            Row(
                modifier = Modifier.padding(vertical = ChemAiMetrics.SpacingXs),
                horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingSm)
            ) {
                Text(text = "•", style = MaterialTheme.typography.bodyMedium, color = ChemAiPalette.InkSoft)
                Text(
                    text = item,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
private fun WorkedExampleCard(example: WorkedExample) {
    ChemCard(modifier = Modifier.fillMaxWidth(), accent = ChemAccents.Mint) {
        Text(
            text = example.title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = ChemAiPalette.Ink
        )
        Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
        Text(
            text = example.problem,
            style = MaterialTheme.typography.bodyMedium,
            color = ChemAiPalette.InkSoft
        )
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        example.steps.forEachIndexed { index, step ->
            Row(
                modifier = Modifier.padding(vertical = ChemAiMetrics.SpacingXs),
                horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingSm)
            ) {
                Text(
                    text = "${index + 1}.",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = ChemAiPalette.Success
                )
                Text(
                    text = step,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
