package com.chemai.learn.ui.screens.balance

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
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import com.chemai.learn.R
import com.chemai.learn.chem.BalanceWalkthrough
import com.chemai.learn.chem.ChemistryException
import com.chemai.learn.chem.EquationBalancer
import com.chemai.learn.chem.ReactionClassifier
import com.chemai.learn.chem.content.ChemistryContent
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemPill
import com.chemai.learn.ui.components.ChemPrimaryButton
import com.chemai.learn.ui.components.ChemSecondaryButton
import com.chemai.learn.ui.components.ChemTextField
import com.chemai.learn.ui.components.ResultLine
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Offline equation balancer. Everything is computed locally by
 * [EquationBalancer] (exact rational Gaussian elimination); no network or AI is
 * involved and subscripts are never modified — only coefficients change.
 */
@Composable
fun BalanceScreen(modifier: Modifier = Modifier) {
    val clipboard = LocalClipboardManager.current
    var input by rememberSaveable { mutableStateOf("") }
    var walkthrough by remember { mutableStateOf<BalanceWalkthrough?>(null) }
    var error by remember { mutableStateOf<String?>(null) }
    var copied by remember { mutableStateOf(false) }

    fun runBalance() {
        copied = false
        val text = input.trim()
        if (text.isEmpty()) {
            walkthrough = null
            error = "Enter an equation to balance."
            return
        }
        try {
            walkthrough = EquationBalancer.walkthrough(text)
            error = null
        } catch (e: ChemistryException) {
            walkthrough = null
            error = e.message
        }
    }

    fun reset() {
        input = ""
        walkthrough = null
        error = null
        copied = false
    }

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
                text = stringResource(R.string.balance_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = stringResource(R.string.balance_subtitle),
                style = MaterialTheme.typography.bodyLarge,
                color = ChemAiPalette.InkMuted
            )
        }

        ChemTextField(
            value = input,
            onValueChange = { input = it },
            label = stringResource(R.string.balance_input_label),
            placeholder = stringResource(R.string.balance_input_hint)
        )

        Text(
            text = stringResource(R.string.balance_arrow_note),
            style = MaterialTheme.typography.bodySmall,
            color = ChemAiPalette.InkMuted
        )

        Row(horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)) {
            ChemPrimaryButton(
                text = stringResource(R.string.balance_action),
                onClick = { runBalance() },
                modifier = Modifier.weight(1f)
            )
            ChemSecondaryButton(
                text = stringResource(R.string.balance_reset),
                onClick = { reset() }
            )
        }

        error?.let {
            ErrorCard(it)
        }

        walkthrough?.let { result ->
            SectionHeader(title = stringResource(R.string.balance_result_title))
            ResultLine(text = result.balancedEquation)

            val reactionType = ReactionClassifier.classify(result.balancedEquation)
            Row(
                horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingSm),
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.balance_reaction_type),
                    style = MaterialTheme.typography.labelMedium,
                    color = ChemAiPalette.InkMuted
                )
                ChemPill(text = reactionType.name)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)) {
                ChemSecondaryButton(
                    text = stringResource(R.string.balance_copy),
                    onClick = {
                        clipboard.setText(AnnotatedString(result.balancedEquation))
                        copied = true
                    },
                    modifier = Modifier.weight(1f)
                )
            }
            if (copied) {
                Text(
                    text = stringResource(R.string.balance_copy_done),
                    style = MaterialTheme.typography.bodySmall,
                    color = ChemAiPalette.Success
                )
            }

            SectionHeader(title = stringResource(R.string.balance_steps_title))

            // Atom count table
            ChemCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = result.partsLabel,
                    style = MaterialTheme.typography.bodySmall,
                    color = ChemAiPalette.InkMuted
                )
                Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
                AtomCountHeader()
                result.atomCounts.forEach { row ->
                    AtomCountLine(
                        element = row.element,
                        beforeLeft = row.beforeLeft,
                        beforeRight = row.beforeRight,
                        afterLeft = row.afterLeft,
                        afterRight = row.afterRight
                    )
                }
            }

            // Teacher-style explanation, one paragraph per step.
            result.teacherNotes.forEachIndexed { index, note ->
                StepCard(index = index + 1, text = note)
            }

            // Final verification of conservation.
            if (result.verification.isNotEmpty()) {
                ChemCard(modifier = Modifier.fillMaxWidth()) {
                    result.verification.forEach { line ->
                        Text(
                            text = "• $line",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(vertical = ChemAiMetrics.SpacingXs)
                        )
                    }
                }
            }
        }

        SectionHeader(title = stringResource(R.string.balance_examples_title))
        Text(
            text = stringResource(R.string.balance_examples_hint),
            style = MaterialTheme.typography.bodySmall,
            color = ChemAiPalette.InkMuted
        )
        ChemistryContent.reactions.forEach { example ->
            ChemCard(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    input = example.unbalanced
                    copied = false
                    walkthrough = null
                    error = null
                }
            ) {
                Text(
                    text = example.unbalanced,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = example.type,
                    style = MaterialTheme.typography.bodySmall,
                    color = ChemAiPalette.InkMuted
                )
            }
        }

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun ErrorCard(message: String) {
    ChemCard(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = ChemAiPalette.Danger
        )
    }
}

@Composable
private fun StepCard(index: Int, text: String) {
    ChemCard(modifier = Modifier.fillMaxWidth()) {
        Row(horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingSm)) {
            ChemPill(text = index.toString())
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun AtomCountHeader() {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Element",
            style = MaterialTheme.typography.labelMedium,
            color = ChemAiPalette.InkMuted,
            modifier = Modifier.weight(1f)
        )
        listOf("Before L", "Before R", "After L", "After R").forEach { label ->
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = ChemAiPalette.InkMuted,
                modifier = Modifier.weight(0.6f)
            )
        }
    }
}

@Composable
private fun AtomCountLine(
    element: String,
    beforeLeft: Int,
    beforeRight: Int,
    afterLeft: Int,
    afterRight: Int
) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = ChemAiMetrics.SpacingXs)) {
        Text(
            text = element,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
        listOf(beforeLeft, beforeRight, afterLeft, afterRight).forEach { value ->
            Text(
                text = value.toString(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(0.6f)
            )
        }
    }
}
