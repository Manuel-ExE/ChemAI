package com.chemai.learn.ui.screens.learn

import androidx.annotation.StringRes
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
import androidx.compose.ui.res.stringResource
import com.chemai.learn.R
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.navigation.ChemRoutes
import com.chemai.learn.ui.theme.ChemAccent
import com.chemai.learn.ui.theme.ChemAccents
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Learn hub. Each card opens a fully offline reference tool built from the
 * content ported from the original ChemAI project.
 */
@Composable
fun LearnScreen(
    onOpenTool: (String) -> Unit,
    onOpenCurriculum: () -> Unit,
    onOpenReview: () -> Unit,
    onOpenExam: () -> Unit,
    onOpenPractical: () -> Unit,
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

        Column(verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingXs)) {
            Text(
                text = stringResource(R.string.learn_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = stringResource(R.string.learn_subtitle),
                style = MaterialTheme.typography.bodyLarge,
                color = ChemAiPalette.InkMuted
            )
        }

        LearnEntryCard(
            title = stringResource(R.string.learn_hub_curriculum_title),
            subtitle = stringResource(R.string.learn_hub_curriculum_subtitle),
            accent = ChemAccents.Mint,
            onClick = onOpenCurriculum
        )
        LearnEntryCard(
            title = stringResource(R.string.learn_hub_review_title),
            subtitle = stringResource(R.string.learn_hub_review_subtitle),
            accent = ChemAccents.Sky,
            onClick = onOpenReview
        )
        LearnEntryCard(
            title = stringResource(R.string.learn_hub_exam_title),
            subtitle = stringResource(R.string.learn_hub_exam_subtitle),
            accent = ChemAccents.Lavender,
            onClick = onOpenExam
        )
        LearnEntryCard(
            title = stringResource(R.string.learn_hub_practical_title),
            subtitle = stringResource(R.string.learn_hub_practical_subtitle),
            accent = ChemAccents.Peach,
            onClick = onOpenPractical
        )

        learnTools().forEach { tool ->
            LearnEntryCard(
                title = stringResource(tool.titleRes),
                subtitle = stringResource(tool.subtitleRes),
                accent = tool.accent,
                onClick = { onOpenTool(tool.id) }
            )
        }

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun LearnEntryCard(
    title: String,
    subtitle: String,
    accent: ChemAccent,
    onClick: () -> Unit
) {
    ChemCard(
        modifier = Modifier.fillMaxWidth(),
        accent = accent,
        onClick = onClick
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = ChemAiPalette.Ink
                )
                Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ChemAiPalette.InkMuted
                )
            }
        }
    }
}

private data class LearnTool(
    val id: String,
    @StringRes val titleRes: Int,
    @StringRes val subtitleRes: Int,
    val accent: ChemAccent
)

private fun learnTools(): List<LearnTool> = listOf(
    LearnTool(ChemRoutes.TOOL_NOTES, R.string.learn_hub_notes_title, R.string.learn_hub_notes_subtitle, ChemAccents.Mint),
    LearnTool(ChemRoutes.TOOL_LESSONS, R.string.learn_hub_lessons_title, R.string.learn_hub_lessons_subtitle, ChemAccents.Sky),
    LearnTool(ChemRoutes.TOOL_GLOSSARY, R.string.learn_hub_glossary_title, R.string.learn_hub_glossary_subtitle, ChemAccents.Lavender),
    LearnTool(ChemRoutes.TOOL_ELEMENTS, R.string.learn_hub_elements_title, R.string.learn_hub_elements_subtitle, ChemAccents.Peach),
    LearnTool(ChemRoutes.TOOL_REACTIONS, R.string.learn_hub_reactions_title, R.string.learn_hub_reactions_subtitle, ChemAccents.Coral),
    LearnTool(ChemRoutes.TOOL_FORMULAS, R.string.learn_hub_formulas_title, R.string.learn_hub_formulas_subtitle, ChemAccents.Sage)
)
