package com.chemai.learn.chem

/**
 * Parses a chemical formula into a count of each element.
 *
 * Port of the original ChemAI `parse()` function (JavaScript). Supported syntax:
 * element symbols (`H`, `Na`), subscripts (`H2O`, `CO2`), brackets with an
 * optional multiplier (`Ca(OH)2`, `(NH4)2SO4`) and whitespace anywhere.
 *
 * This is pure, deterministic string arithmetic — no AI is involved, and
 * subscripts are never rewritten.
 */
object FormulaParser {

    private val TOKEN = Regex("[A-Z][a-z]?|\\d+|[()]")
    private val DIGITS = Regex("\\d+")
    private val WHITESPACE = Regex("\\s")

    /**
     * @return a map of element symbol -> atom count, preserving first-seen order.
     * @throws ChemistryException on malformed formulas.
     */
    fun parse(formula: String): Map<String, Int> {
        formula.ifBlank { throw ChemistryException("Invalid formula") }
        val cleaned = formula.replace(WHITESPACE, "")
        val tokens = TOKEN.findAll(cleaned).map { it.value }.toList()
        if (tokens.isEmpty()) throw ChemistryException("Invalid formula")

        // Stack of element->count maps; one per open bracket group plus the root.
        val stack = ArrayDeque<MutableMap<String, Int>>()
        stack.addLast(LinkedHashMap())

        var i = 0
        while (i < tokens.size) {
            val token = tokens[i]
            i++
            when {
                token == "(" -> stack.addLast(LinkedHashMap())

                token == ")" -> {
                    if (stack.size < 2) throw ChemistryException("Unmatched closing bracket in '$formula'")
                    val group = stack.removeLast()
                    val next = tokens.getOrNull(i)
                    val multiplier = if (next != null && DIGITS.matches(next)) {
                        i++
                        next.toInt()
                    } else 1
                    val top = stack.last()
                    for ((element, count) in group) {
                        top[element] = (top[element] ?: 0) + count * multiplier
                    }
                }

                DIGITS.matches(token) -> throw ChemistryException("Unexpected number in '$formula'")

                else -> {
                    val next = tokens.getOrNull(i)
                    val multiplier = if (next != null && DIGITS.matches(next)) {
                        i++
                        next.toInt()
                    } else 1
                    val top = stack.last()
                    top[token] = (top[token] ?: 0) + multiplier
                }
            }
        }

        if (stack.size != 1) throw ChemistryException("Unbalanced brackets in '$formula'")
        val result = stack.last()
        if (result.isEmpty()) throw ChemistryException("Invalid formula")
        return result
    }
}
