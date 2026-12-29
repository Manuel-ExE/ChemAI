package com.chemai.learn.chem.content

/**
 * Built-in chemistry formula reference. Port of the original ChemAI
 * `formulaReference()` list (custom user formulas are not carried over — the
 * native app keeps the reference read-only and offline).
 */
object FormulaReference {

    data class Formula(val name: String, val lines: List<String>)

    val builtIn: List<Formula> = listOf(
        Formula("Moles and mass", listOf("n = m \u00f7 M", "m = n \u00d7 M")),
        Formula("Molarity", listOf("M = n \u00f7 V", "n = M \u00d7 V")),
        Formula("Dilution", listOf("C\u2081V\u2081 = C\u2082V\u2082")),
        Formula("Particles", listOf("N = n \u00d7 N\u2090, where N\u2090 \u2248 6.022 \u00d7 10\u00b2\u00b3 mol\u207b\u00b9")),
        Formula(
            "Gas laws",
            listOf(
                "PV = nRT",
                "P\u2081V\u2081 = P\u2082V\u2082 at constant temperature",
                "V\u2081/T\u2081 = V\u2082/T\u2082 at constant pressure"
            )
        ),
        Formula("Density", listOf("\u03c1 = m \u00f7 V")),
        Formula("Percentage yield", listOf("% yield = actual yield \u00f7 theoretical yield \u00d7 100")),
        Formula("Percentage purity", listOf("% purity = mass of pure substance \u00f7 mass of sample \u00d7 100")),
        Formula(
            "Empirical formula",
            listOf("Convert each element mass to moles, divide by the smallest mole value, then multiply to obtain whole-number ratios.")
        ),
        Formula("pH and pOH", listOf("pH = \u2212log[H\u207a]", "pOH = \u2212log[OH\u207b]", "At 25\u00b0C, pH + pOH = 14")),
        Formula("Concentration", listOf("Concentration = amount of solute \u00f7 volume of solution")),
        Formula("Rate of reaction", listOf("Rate = change in concentration \u00f7 time")),
        Formula(
            "Equilibrium constant",
            listOf("For aA + bB \u21cc cC + dD, Kc = [C]^c[D]^d \u00f7 [A]^a[B]^b")
        ),
        Formula("Heat energy", listOf("Q = mc\u0394T")),
        Formula("Faraday/electrolysis", listOf("Q = It"))
    )
}
