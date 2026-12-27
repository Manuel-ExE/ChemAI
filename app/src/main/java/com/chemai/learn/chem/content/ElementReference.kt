package com.chemai.learn.chem.content

/**
 * Extra reference detail for an element. Port of the original ChemAI
 * `cebElementFacts()` (electron shell arrangement, group, common oxidation
 * states, example compounds) and the `elementInfo()` state/role logic.
 */
object ElementReference {

    data class ElementFacts(
        val symbol: String,
        val name: String,
        val number: Int,
        val atomicMass: Double,
        val stateAtRoomTemperature: String,
        val shells: String,
        val groupFamily: String,
        val oxidationStates: String,
        val exampleCompounds: String,
        val uses: String,
        val radioactiveNote: String?
    )

    private val SHELL_FILL = listOf(
        1 to 2, 2 to 2, 2 to 6, 3 to 2, 3 to 6, 4 to 2, 3 to 10, 4 to 6, 5 to 2, 4 to 10,
        5 to 6, 6 to 2, 4 to 14, 5 to 10, 6 to 6, 7 to 2, 5 to 14, 6 to 10, 7 to 6
    )

    private val GROUPS = mapOf(
        "H" to "1", "Li" to "1", "Na" to "1", "K" to "1", "Rb" to "1", "Cs" to "1", "Fr" to "1",
        "Be" to "2", "Mg" to "2", "Ca" to "2", "Sr" to "2", "Ba" to "2", "Ra" to "2",
        "B" to "13", "Al" to "13", "Ga" to "13", "In" to "13", "Tl" to "13",
        "C" to "14", "Si" to "14", "Ge" to "14", "Sn" to "14", "Pb" to "14",
        "N" to "15", "P" to "15", "As" to "15", "Sb" to "15", "Bi" to "15",
        "O" to "16", "S" to "16", "Se" to "16", "Te" to "16", "Po" to "16",
        "F" to "17", "Cl" to "17", "Br" to "17", "I" to "17", "At" to "17",
        "He" to "18", "Ne" to "18", "Ar" to "18", "Kr" to "18", "Xe" to "18", "Rn" to "18"
    )

    private val OXIDATION_STATES = mapOf(
        "H" to "+1, \u22121", "O" to "\u22122 usually", "F" to "\u22121",
        "Cl" to "\u22121, +1, +3, +5, +7", "Na" to "+1", "K" to "+1", "Mg" to "+2", "Ca" to "+2",
        "Al" to "+3", "Zn" to "+2", "Ag" to "+1", "Fe" to "+2, +3", "Cu" to "+1, +2",
        "C" to "\u22124 to +4", "N" to "\u22123 to +5", "S" to "\u22122, +4, +6", "P" to "\u22123, +3, +5"
    )

    private val EXAMPLE_COMPOUNDS = mapOf(
        "H" to "Water (H\u2082O), hydrogen chloride (HCl)",
        "O" to "Water (H\u2082O), silicon dioxide (SiO\u2082)",
        "C" to "Carbon dioxide (CO\u2082), methane (CH\u2084), calcium carbonate (CaCO\u2083)",
        "Na" to "Sodium chloride (NaCl), sodium hydroxide (NaOH)",
        "Cl" to "Sodium chloride (NaCl), hydrochloric acid (HCl)",
        "Ca" to "Calcium carbonate (CaCO\u2083), calcium oxide (CaO)",
        "Fe" to "Iron(II) oxide (FeO), iron(III) oxide (Fe\u2082O\u2083)",
        "N" to "Ammonia (NH\u2083), nitric acid (HNO\u2083)",
        "S" to "Sulfur dioxide (SO\u2082), sulfuric acid (H\u2082SO\u2084)",
        "Mg" to "Magnesium oxide (MgO), magnesium chloride (MgCl\u2082)"
    )

    private val KNOWN_STATES = mapOf(
        "H" to "Gas", "He" to "Gas", "Li" to "Solid", "Be" to "Solid", "B" to "Solid", "C" to "Solid",
        "N" to "Gas", "O" to "Gas", "F" to "Gas", "Ne" to "Gas", "Na" to "Solid", "Mg" to "Solid",
        "Al" to "Solid", "Si" to "Solid", "P" to "Solid", "S" to "Solid", "Cl" to "Gas", "Ar" to "Gas",
        "K" to "Solid", "Ca" to "Solid", "Fe" to "Solid", "Cu" to "Solid", "Zn" to "Solid",
        "Br" to "Liquid", "Hg" to "Liquid", "I" to "Solid"
    )

    fun factsFor(symbol: String): ElementFacts? {
        val element = ElementData.bySymbol[symbol] ?: return null
        val z = element.number
        val shells = shellArrangement(z)
        val group = GROUPS[symbol] ?: when {
            z in 57..71 -> "Lanthanide series"
            z in 89..103 -> "Actinide series"
            (z in 21..30) || (z in 39..48) || (z in 72..80) -> "Transition metal group varies"
            else -> "Consult a detailed periodic table"
        }
        val uses = if (z >= 104) {
            "A synthetic superheavy element studied mainly to understand nuclear stability and the " +
                "limits of the periodic table."
        } else {
            CurriculumData.elementUses[symbol]
                ?: "Used in chemistry, materials, research or industry depending on the element."
        }
        val radioactive = if (z >= 84) "Radioactive or no stable isotopes are known for this element." else null
        return ElementFacts(
            symbol = element.symbol,
            name = element.name,
            number = z,
            atomicMass = element.atomicMass,
            stateAtRoomTemperature = KNOWN_STATES[symbol] ?: "Varies",
            shells = shells,
            groupFamily = if (group.first().isDigit()) "Group $group" else group,
            oxidationStates = OXIDATION_STATES[symbol] ?: "Varies with compound",
            exampleCompounds = EXAMPLE_COMPOUNDS[symbol] ?: "Depends on oxidation state and reaction conditions",
            uses = uses,
            radioactiveNote = radioactive
        )
    }

    /** Approximate electrons-per-shell arrangement (introductory, not orbital notation). */
    private fun shellArrangement(z: Int): String {
        var remaining = z
        val counts = linkedMapOf<Int, Int>()
        for ((shell, capacity) in SHELL_FILL) {
            if (remaining <= 0) break
            val value = minOf(remaining, capacity)
            counts[shell] = (counts[shell] ?: 0) + value
            remaining -= value
        }
        return counts.entries.sortedBy { it.key }.joinToString(", ") { it.value.toString() }
    }
}
