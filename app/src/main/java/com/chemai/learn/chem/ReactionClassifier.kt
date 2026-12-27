package com.chemai.learn.chem

/**
 * Classifies a reaction into the common classroom families.
 * Port of the original ChemAI `explainReactionType()`.
 */
object ReactionClassifier {

    data class ReactionType(val name: String, val reason: String)

    private val SIDE_SEPARATOR = Regex("(?:->|\u2192|=)")

    fun classify(equation: String): ReactionType {
        val parts = equation.split(SIDE_SEPARATOR)
        if (parts.size != 2) {
            return ReactionType("Unknown", "Enter a complete reaction with reactants and products.")
        }
        val left = parts[0].split("+").map { it.trim() }.filter { it.isNotEmpty() }
        val right = parts[1].split("+").map { it.trim() }.filter { it.isNotEmpty() }

        val elementOnly = { s: String -> Regex("^[A-Z][a-z]?$").matches(s) }
        val isO2 = { s: String -> Regex("^O2$").matches(s.replace(Regex("\\s"), "")) }
        val hasOH = { s: String -> s.contains("OH") }
        val hasCarbonHydrogen = { s: String -> s.contains("C") && s.contains("H") }

        if (left.size == 2 && right.size == 1) {
            return ReactionType("Synthesis / combination", "Two reactants combine to form one product.")
        }
        if (left.size == 1 && right.size >= 2) {
            return ReactionType("Decomposition", "One compound breaks down into two or more products.")
        }
        if (left.size == 2 && right.size == 2) {
            if (left.any(elementOnly) && right.any(elementOnly)) {
                return ReactionType(
                    "Single displacement",
                    "An element reacts with a compound and another element is released."
                )
            }
            val acidLike = left.any { Regex("^H[A-Z0-9(]").containsMatchIn(it) }
            if ((acidLike && left.any(hasOH)) || (acidLike && right.any { it == "H2O" })) {
                return ReactionType(
                    "Acid\u2013base neutralization",
                    "An acid and a base react to form a salt and water."
                )
            }
            return ReactionType(
                "Double displacement / metathesis",
                "Two compounds exchange ions to form two new compounds."
            )
        }
        if (left.size >= 2 && left.any(isO2) && left.any(hasCarbonHydrogen)) {
            return ReactionType(
                "Combustion",
                "A carbon/hydrogen-containing reactant reacts with oxygen; this is the characteristic combustion pattern."
            )
        }
        if (left.any(isO2) && right.any { it.contains("O") }) {
            return ReactionType(
                "Oxidation / redox",
                "Oxygen participates in the reaction; oxidation-state changes may be involved."
            )
        }
        return ReactionType(
            "Redox or other reaction",
            "The formula pattern does not match the common classroom families above. Check oxidation states to classify it precisely."
        )
    }
}
