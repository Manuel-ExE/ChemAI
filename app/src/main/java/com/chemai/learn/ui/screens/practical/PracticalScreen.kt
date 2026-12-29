package com.chemai.learn.ui.screens.practical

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.chemai.learn.chem.content.practical.PracticalExperiment
import com.chemai.learn.chem.content.practical.PracticalGuide
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemPill
import com.chemai.learn.ui.components.ChemSecondaryButton
import com.chemai.learn.ui.components.ChemTopBar
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.theme.ChemAccents
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Practical chemistry learning module. Lists the standard senior-secondary
 * laboratory exercises; opening one shows its aim, apparatus, procedure,
 * expected observations, conclusion and precautions, plus the general
 * technique tips and safety rules that the practical paper rewards.
 * Entirely offline static content.
 */
@Composable
fun PracticalScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selected by rememberSaveable { mutableStateOf(-1) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingLg)
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        ChemTopBar(title = "Practical chemistry", onBack = onBack)

        if (selected >= 0 && selected < PracticalGuide.experiments.size) {
            ExperimentDetail(
                experiment = PracticalGuide.experiments[selected],
                onBack = { selected = -1 }
            )
            Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
            return@Column
        }

        Text(
            text = "The standard laboratory exercises, written the way the practical " +
                "paper examines them: aim, method, observations, conclusion and precautions.",
            style = MaterialTheme.typography.bodyLarge,
            color = ChemAiPalette.InkMuted
        )

        SectionHeader(title = "Experiments")
        PracticalGuide.experiments.forEachIndexed { index, experiment ->
            ChemCard(
                modifier = Modifier.fillMaxWidth(),
                accent = ChemAccents.Mint,
                onClick = { selected = index }
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = experiment.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = ChemAiPalette.Ink,
                        modifier = Modifier.weight(1f)
                    )
                    ChemPill(text = "Open")
                }
                Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
                Text(
                    text = experiment.aim,
                    style = MaterialTheme.typography.bodySmall,
                    color = ChemAiPalette.InkMuted,
                    maxLines = 2
                )
            }
        }

        SectionHeader(title = "Golden rules")
        ChemCard(modifier = Modifier.fillMaxWidth()) {
            PracticalGuide.generalTips.forEach { tip -> Bullet(tip) }
        }

        SectionHeader(title = "Safety")
        PracticalGuide.safetyRules.forEach { (hazard, control) ->
            ChemCard(modifier = Modifier.fillMaxWidth(), accent = ChemAccents.Coral) {
                Text(
                    text = hazard,
                    style = MaterialTheme.typography.titleSmall,
                    color = ChemAiPalette.Ink
                )
                Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
                Text(
                    text = control,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ChemAiPalette.InkMuted
                )
            }
        }

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun ExperimentDetail(experiment: PracticalExperiment, onBack: () -> Unit) {
    ChemSecondaryButton(text = "All experiments", onClick = onBack)

    Text(
        text = experiment.title,
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface
    )

    DetailBlock(title = "Aim", lines = listOf(experiment.aim))
    DetailBlock(title = "Apparatus", lines = experiment.apparatus)
    DetailBlock(title = "Procedure", lines = experiment.procedure, numbered = true)
    DetailBlock(title = "Observations", lines = experiment.observations)
    DetailBlock(title = "Conclusion", lines = listOf(experiment.conclusion))
    DetailBlock(title = "Precautions", lines = experiment.precautions)
}

@Composable
private fun DetailBlock(title: String, lines: List<String>, numbered: Boolean = false) {
    SectionHeader(title = title)
    ChemCard(modifier = Modifier.fillMaxWidth()) {
        lines.forEachIndexed { index, line ->
            if (numbered) {
                Numbered(index + 1, line)
            } else {
                Bullet(line)
            }
        }
    }
}

@Composable
private fun Bullet(text: String) {
    Row(
        modifier = Modifier.padding(vertical = ChemAiMetrics.SpacingXs),
        horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingSm)
    ) {
        Text(
            text = "•",
            style = MaterialTheme.typography.bodyMedium,
            color = ChemAiPalette.InkMuted
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun Numbered(number: Int, text: String) {
    Row(
        modifier = Modifier.padding(vertical = ChemAiMetrics.SpacingXs),
        horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingSm)
    ) {
        Text(
            text = "$number.",
            style = MaterialTheme.typography.bodyMedium,
            color = ChemAiPalette.InkMuted
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
