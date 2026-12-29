package com.chemai.learn.ui.screens.calculator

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.chemai.learn.R
import com.chemai.learn.chem.ChemistryException
import com.chemai.learn.chem.ExpressionCalculator
import com.chemai.learn.chem.MolarMass
import com.chemai.learn.chem.UnitConverter
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemDropdown
import com.chemai.learn.ui.components.ChemPrimaryButton
import com.chemai.learn.ui.components.ChemSegmentedTabs
import com.chemai.learn.ui.components.ChemTextField
import com.chemai.learn.ui.components.KeyValueRow
import com.chemai.learn.ui.components.ResultLine
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Offline chemistry calculator: molar mass, unit conversion and a scientific
 * expression evaluator. All three reuse the ported ChemAI engine classes so the
 * numerics match the original project exactly.
 */
@Composable
fun CalculatorScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var tab by rememberSaveable { mutableStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingLg)
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        com.chemai.learn.ui.components.ChemTopBar(
            title = stringResource(R.string.calculator_title),
            onBack = onBack
        )

        ChemSegmentedTabs(
            options = listOf(
                stringResource(R.string.calc_tab_molar),
                stringResource(R.string.calc_tab_units),
                stringResource(R.string.calc_tab_expression)
            ),
            selectedIndex = tab,
            onSelect = { tab = it }
        )

        when (tab) {
            0 -> MolarMassTab()
            1 -> UnitsTab()
            else -> ExpressionTab()
        }

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun MolarMassTab() {
    var formula by rememberSaveable { mutableStateOf("") }
    var result by remember { mutableStateOf<MolarMass.Result?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)) {
        ChemTextField(
            value = formula,
            onValueChange = { formula = it },
            label = stringResource(R.string.calc_molar_label),
            placeholder = stringResource(R.string.calc_molar_hint)
        )
        ChemPrimaryButton(
            text = stringResource(R.string.calc_molar_action),
            onClick = {
                if (formula.isBlank()) {
                    result = null
                    error = "Enter a chemical formula."
                    return@ChemPrimaryButton
                }
                try {
                    result = MolarMass.calculate(formula)
                    error = null
                } catch (e: ChemistryException) {
                    result = null
                    error = e.message
                }
            }
        )
        error?.let { ErrorLine(it) }
        result?.let { r ->
            SectionHeader(title = stringResource(R.string.calc_molar_result))
            ResultLine(text = r.formattedTotal())
            ChemCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.calc_molar_working),
                    style = MaterialTheme.typography.labelMedium,
                    color = ChemAiPalette.InkMuted
                )
                Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
                Text(
                    text = r.breakdown(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
                Text(
                    text = r.contributions.joinToString("\n") {
                        "${it.element}: ${it.count} \u00d7 ${mass(it.atomicMass)} = " +
                            "${mass(it.subtotal)} g/mol"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = ChemAiPalette.InkMuted
                )
            }
        }
    }
}

@Composable
private fun UnitsTab() {
    val categories = UnitConverter.categoryNames
    var category by rememberSaveable { mutableStateOf(categories.first()) }
    var value by rememberSaveable { mutableStateOf("") }
    var fromUnit by rememberSaveable { mutableStateOf(UnitConverter.unitsOf(categories.first()).first()) }
    var toUnit by rememberSaveable { mutableStateOf(UnitConverter.unitsOf(categories.first()).last()) }
    var result by remember { mutableStateOf<String?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    val units = UnitConverter.unitsOf(category)

    Column(verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)) {
        ChemDropdown(
            label = "Category",
            selected = category,
            options = categories,
            onSelect = { newCategory ->
                category = newCategory
                val newUnits = UnitConverter.unitsOf(newCategory)
                fromUnit = newUnits.first()
                toUnit = newUnits.last()
                result = null
                error = null
            }
        )
        ChemTextField(
            value = value,
            onValueChange = { value = it },
            label = stringResource(R.string.calc_units_value),
            keyboardType = KeyboardType.Decimal
        )
        Row(horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)) {
            ChemDropdown(
                label = stringResource(R.string.calc_units_from),
                selected = fromUnit,
                options = units,
                onSelect = { fromUnit = it },
                modifier = Modifier.weight(1f)
            )
            ChemDropdown(
                label = stringResource(R.string.calc_units_to),
                selected = toUnit,
                options = units,
                onSelect = { toUnit = it },
                modifier = Modifier.weight(1f)
            )
        }
        ChemPrimaryButton(
            text = stringResource(R.string.calc_units_action),
            onClick = {
                val numeric = value.trim().toDoubleOrNull()
                if (numeric == null) {
                    result = null
                    error = "Enter a valid number to convert."
                    return@ChemPrimaryButton
                }
                try {
                    val converted = UnitConverter.convert(numeric, category, fromUnit, category, toUnit)
                    result = "${UnitConverter.format(numeric)} $fromUnit = " +
                        "${UnitConverter.format(converted)} $toUnit"
                    error = null
                } catch (e: ChemistryException) {
                    result = null
                    error = e.message
                }
            }
        )
        error?.let { ErrorLine(it) }
        result?.let {
            SectionHeader(title = stringResource(R.string.calc_units_result))
            ResultLine(text = it)
            ChemCard(modifier = Modifier.fillMaxWidth()) {
                KeyValueRow(label = "Category", value = category)
                KeyValueRow(label = "From", value = "$value $fromUnit")
                KeyValueRow(label = "To", value = it.substringAfter("= ").trim())
            }
        }
    }
}

@Composable
private fun ExpressionTab() {
    val calculator = remember { ExpressionCalculator() }
    var expression by rememberSaveable { mutableStateOf("") }
    var degrees by rememberSaveable { mutableStateOf(true) }
    var result by remember { mutableStateOf<String?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    Column(verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)) {
        ChemSegmentedTabs(
            options = listOf(
                stringResource(R.string.calc_expr_degrees),
                stringResource(R.string.calc_expr_radians)
            ),
            selectedIndex = if (degrees) 0 else 1,
            onSelect = { degrees = it == 0 }
        )
        ChemTextField(
            value = expression,
            onValueChange = { expression = it },
            label = stringResource(R.string.calc_expr_label),
            placeholder = stringResource(R.string.calc_expr_hint),
            keyboardType = KeyboardType.Ascii
        )
        ChemPrimaryButton(
            text = stringResource(R.string.calc_expr_action),
            onClick = {
                if (expression.isBlank()) {
                    result = null
                    error = "Enter an expression to evaluate."
                    return@ChemPrimaryButton
                }
                try {
                    calculator.degrees = degrees
                    val value = calculator.evaluate(expression)
                    result = UnitConverter.format(value, 10)
                    error = null
                } catch (e: ChemistryException) {
                    result = null
                    error = e.message
                }
            }
        )
        error?.let { ErrorLine(it) }
        result?.let {
            SectionHeader(title = stringResource(R.string.calc_expr_result))
            ResultLine(text = it)
            if (calculator.answer != 0.0) {
                ChemCard(modifier = Modifier.fillMaxWidth()) {
                    KeyValueRow(label = "ANS (last answer)", value = UnitConverter.format(calculator.answer, 10))
                }
            }
        }
        Text(
            text = stringResource(R.string.calc_expr_help),
            style = MaterialTheme.typography.bodySmall,
            color = ChemAiPalette.InkMuted
        )
    }
}

@Composable
private fun ErrorLine(message: String) {
    ChemCard(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = ChemAiPalette.Danger
        )
    }
}

private fun mass(value: Double): String = String.format(java.util.Locale.US, "%.3f", value)
