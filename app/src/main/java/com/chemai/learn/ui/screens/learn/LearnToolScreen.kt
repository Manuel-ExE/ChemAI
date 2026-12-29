package com.chemai.learn.ui.screens.learn

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.chemai.learn.R
import com.chemai.learn.chem.content.ChemistryContent
import com.chemai.learn.chem.content.CurriculumNotes
import com.chemai.learn.chem.content.ElementData
import com.chemai.learn.chem.content.ElementReference
import com.chemai.learn.chem.content.FormulaReference
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemDropdown
import com.chemai.learn.ui.components.ChemPill
import com.chemai.learn.ui.components.ChemSegmentedTabs
import com.chemai.learn.ui.components.ChemTextField
import com.chemai.learn.ui.components.ChemTopBar
import com.chemai.learn.ui.components.KeyValueRow
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.navigation.ChemRoutes
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Host for the six offline Learn tools. The [tool] argument comes from the
 * parameterised navigation route [ChemRoutes.LEARN_TOOL_PATTERN].
 */
@Composable
fun LearnToolScreen(
    tool: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    when (tool) {
        ChemRoutes.TOOL_NOTES -> NotesTool(onBack, modifier)
        ChemRoutes.TOOL_LESSONS -> LessonsTool(onBack, modifier)
        ChemRoutes.TOOL_GLOSSARY -> GlossaryTool(onBack, modifier)
        ChemRoutes.TOOL_ELEMENTS -> ElementsTool(onBack, modifier)
        ChemRoutes.TOOL_REACTIONS -> ReactionsTool(onBack, modifier)
        ChemRoutes.TOOL_FORMULAS -> FormulasTool(onBack, modifier)
        else -> ToolShell(stringResource(R.string.learn_title), onBack, modifier) {}
    }
}

/** Shared scrollable shell with a back bar. */
@Composable
private fun ToolShell(
    title: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        ChemTopBar(title = title, onBack = onBack)
        content()
        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun NoteSection(title: String, body: String) {
    SectionHeader(title = title)
    ChemCard(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = body,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun NotesTool(onBack: () -> Unit, modifier: Modifier) {
    val levels = CurriculumNotes.levels
    var level by rememberSaveable { mutableStateOf(levels.first()) }
    var term by rememberSaveable { mutableStateOf(CurriculumNotes.termsFor(levels.first()).first()) }
    var selected by remember { mutableStateOf<String?>(null) }

    val current = selected
    if (current == null) {
        val terms = CurriculumNotes.termsFor(level)
        val topics = remember(level, term) { CurriculumNotes.topicsFor(level, term) }
        ToolShell(stringResource(R.string.learn_hub_notes_title), onBack, modifier) {
            Text(
                text = stringResource(R.string.learn_pick_level),
                style = MaterialTheme.typography.labelMedium,
                color = ChemAiPalette.InkMuted
            )
            ChemSegmentedTabs(
                options = levels,
                selectedIndex = levels.indexOf(level).coerceAtLeast(0),
                onSelect = { index ->
                    level = levels[index]
                    term = CurriculumNotes.termsFor(level).first()
                }
            )
            ChemDropdown(
                label = stringResource(R.string.learn_pick_term),
                selected = term,
                options = terms,
                onSelect = { term = it }
            )
            topics.forEach { topic ->
                ChemCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { selected = topic }
                ) {
                    Text(
                        text = topic,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    } else {
        val lesson = remember(current) { CurriculumNotes.lessonFor(current) }
        ToolShell(current, onBack = { selected = null }, modifier = modifier) {
            ChemCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = lesson.specific,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            NoteSection(stringResource(R.string.learn_how_it_works), lesson.howItWorks)
            NoteSection(stringResource(R.string.learn_working), lesson.workedExample)
            NoteSection(stringResource(R.string.learn_applications), lesson.applications)
            NoteSection(stringResource(R.string.learn_mistakes), lesson.commonMistakes)
            NoteSection(stringResource(R.string.learn_recap), lesson.quickRecap)
        }
    }
}

@Composable
private fun LessonsTool(onBack: () -> Unit, modifier: Modifier) {
    var selected by remember { mutableStateOf<Int?>(null) }
    val current = selected
    if (current == null) {
        ToolShell(stringResource(R.string.learn_hub_lessons_title), onBack, modifier) {
            ChemistryContent.lessons.forEachIndexed { index, lesson ->
                ChemCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { selected = index }
                ) {
                    Text(
                        text = lesson.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    } else {
        val lesson = ChemistryContent.lessons[current]
        ToolShell(lesson.title, onBack = { selected = null }, modifier = modifier) {
            NoteSection(stringResource(R.string.learn_how_it_works), lesson.explanation)
            NoteSection(stringResource(R.string.learn_working), lesson.workedExample)
        }
    }
}

@Composable
private fun GlossaryTool(onBack: () -> Unit, modifier: Modifier) {
    var query by rememberSaveable { mutableStateOf("") }
    val results = remember(query) {
        ChemistryContent.glossary.filter {
            it.term.contains(query, ignoreCase = true) || it.definition.contains(query, ignoreCase = true)
        }
    }
    ToolShell(stringResource(R.string.learn_hub_glossary_title), onBack, modifier) {
        ChemTextField(
            value = query,
            onValueChange = { query = it },
            label = stringResource(R.string.learn_search_glossary)
        )
        if (results.isEmpty()) {
            Text(
                text = stringResource(R.string.learn_no_results),
                style = MaterialTheme.typography.bodyMedium,
                color = ChemAiPalette.InkMuted
            )
        } else {
            results.forEach { term ->
                ChemCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = term.term,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
                    Text(
                        text = term.definition,
                        style = MaterialTheme.typography.bodyMedium,
                        color = ChemAiPalette.InkMuted
                    )
                }
            }
        }
    }
}

@Composable
private fun ElementsTool(onBack: () -> Unit, modifier: Modifier) {
    var query by rememberSaveable { mutableStateOf("") }
    var selected by remember { mutableStateOf<String?>(null) }
    val current = selected
    if (current == null) {
        val results = remember(query) {
            ElementData.elements.filter {
                it.symbol.contains(query, ignoreCase = true) || it.name.contains(query, ignoreCase = true)
            }
        }
        ToolShell(stringResource(R.string.learn_hub_elements_title), onBack, modifier) {
            ChemTextField(
                value = query,
                onValueChange = { query = it },
                label = stringResource(R.string.learn_search_elements)
            )
            if (results.isEmpty()) {
                Text(
                    text = stringResource(R.string.learn_no_results),
                    style = MaterialTheme.typography.bodyMedium,
                    color = ChemAiPalette.InkMuted
                )
            } else {
                results.forEach { element ->
                    ChemCard(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { selected = element.symbol }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${element.name} (${element.symbol})",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Z = ${element.number}",
                                style = MaterialTheme.typography.bodySmall,
                                color = ChemAiPalette.InkMuted
                            )
                        }
                    }
                }
            }
        }
    } else {
        val element = ElementData.bySymbol[current]
        val facts = ElementReference.factsFor(current)
        ToolShell(facts?.name ?: current, onBack = { selected = null }, modifier = modifier) {
            if (element != null) {
                ChemCard(modifier = Modifier.fillMaxWidth()) {
                    KeyValueRow(label = "Symbol", value = element.symbol)
                    KeyValueRow(label = "Atomic number", value = element.number.toString())
                    KeyValueRow(label = stringResource(R.string.learn_element_mass), value = "${element.atomicMass} g/mol")
                }
            }
            facts?.let { f ->
                ChemCard(modifier = Modifier.fillMaxWidth()) {
                    KeyValueRow(label = stringResource(R.string.learn_element_state), value = f.stateAtRoomTemperature)
                    KeyValueRow(label = stringResource(R.string.learn_element_shells), value = f.shells)
                    KeyValueRow(label = stringResource(R.string.learn_element_group), value = f.groupFamily)
                    KeyValueRow(label = stringResource(R.string.learn_element_oxidation), value = f.oxidationStates)
                    KeyValueRow(label = stringResource(R.string.learn_element_compounds), value = f.exampleCompounds)
                    KeyValueRow(label = stringResource(R.string.learn_element_uses), value = f.uses)
                    f.radioactiveNote?.let { note -> KeyValueRow(label = "Note", value = note) }
                }
            }
        }
    }
}

@Composable
private fun ReactionsTool(onBack: () -> Unit, modifier: Modifier) {
    ToolShell(stringResource(R.string.learn_hub_reactions_title), onBack, modifier) {
        ChemistryContent.reactions.forEach { example ->
            ChemCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = example.unbalanced,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ChemAiPalette.InkMuted
                )
                Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
                Text(
                    text = example.balanced,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
                ChemPill(text = example.type)
            }
        }
    }
}

@Composable
private fun FormulasTool(onBack: () -> Unit, modifier: Modifier) {
    ToolShell(stringResource(R.string.learn_hub_formulas_title), onBack, modifier) {
        FormulaReference.builtIn.forEach { formula ->
            ChemCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = formula.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
                formula.lines.forEach { line ->
                    Text(
                        text = line,
                        style = MaterialTheme.typography.bodyMedium,
                        color = ChemAiPalette.InkMuted,
                        modifier = Modifier.padding(vertical = ChemAiMetrics.SpacingXs)
                    )
                }
            }
        }
    }
}
