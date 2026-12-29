package com.chemai.learn.chem

import com.chemai.learn.chem.content.ElementData

/**
 * Molar-mass calculator. Port of the original ChemAI `molar()` logic.
 *
 * Sums each element's standard atomic mass multiplied by the number of atoms in
 * the parsed formula and reports the contribution of every element so the
 * working can be shown to the learner.
 */
object MolarMass {

    data class Contribution(val element: String, val count: Int, val atomicMass: Double) {
        val subtotal: Double get() = count * atomicMass
    }

    data class Result(
        val formula: String,
        val total: Double,
        val contributions: List<Contribution>
    ) {
        /** e.g. `18.016 g/mol` */
        fun formattedTotal(): String = formatMass(total) + " g/mol"

        /** e.g. `H: 2 × 1.008 • O: 1 × 15.999` */
        fun breakdown(): String = contributions.joinToString(" \u2022 ") {
            "${it.element}: ${it.count} \u00d7 ${formatMass(it.atomicMass)}"
        }
    }

    /**
     * @throws ChemistryException when the formula is malformed or contains an
     *   unknown element symbol.
     */
    fun calculate(formula: String): Result {
        val parsed = FormulaParser.parse(formula)
        val unknown = parsed.keys.filter { it !in ElementData.atomicMass }
        if (unknown.isNotEmpty()) {
            throw ChemistryException(
                "Unknown element symbol(s): ${unknown.joinToString(", ")}. Check the formula."
            )
        }
        val contributions = parsed.map { (element, count) ->
            Contribution(element, count, ElementData.atomicMass.getValue(element))
        }
        val total = contributions.sumOf { it.subtotal }
        if (total <= 0.0) throw ChemistryException("Check the formula and element symbols.")
        return Result(formula, total, contributions)
    }

    private fun formatMass(value: Double): String = String.format(java.util.Locale.US, "%.3f", value)
}
