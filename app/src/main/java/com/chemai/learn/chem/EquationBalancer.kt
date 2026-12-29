package com.chemai.learn.chem

import java.math.BigInteger

/** A successfully balanced chemical equation. */
data class BalancedEquation(
    val left: List<String>,
    val right: List<String>,
    val coefficients: List<Int>
) {
    val leftCoefficients: List<Int> get() = coefficients.take(left.size)
    val rightCoefficients: List<Int> get() = coefficients.drop(left.size)

    /** Compact display form, e.g. `2H2 + O2 → 2H2O`. */
    fun formatted(): String = format(left, right, coefficients)

    companion object {
        fun format(left: List<String>, right: List<String>, coefficients: List<Int>): String {
            val l = left.mapIndexed { i, f -> term(coefficients[i], f) }.joinToString(" + ")
            val r = right.mapIndexed { i, f -> term(coefficients[left.size + i], f) }.joinToString(" + ")
            return "$l \u2192 $r"
        }

        private fun term(coefficient: Int, formula: String): String =
            if (coefficient == 1) formula else "$coefficient$formula"
    }
}

/** One row of the "count every atom" table in the step-by-step walkthrough. */
data class AtomCountRow(
    val element: String,
    val beforeLeft: Int,
    val beforeRight: Int,
    val afterLeft: Int,
    val afterRight: Int
)

/** Structured, teacher-style walkthrough that the UI renders natively. */
data class BalanceWalkthrough(
    val originalEquation: String,
    val balancedEquation: String,
    val partsLabel: String,
    val atomCounts: List<AtomCountRow>,
    val teacherNotes: List<String>,
    val coefficientChoices: String,
    val verification: List<String>
)

/**
 * Balances chemical equations using exact rational Gaussian elimination.
 *
 * Direct port of the original ChemAI `balEq()` and `stepByStepForEquation()`
 * functions. Coefficients are placed in front of formulas only; subscripts are
 * never altered.
 */
object EquationBalancer {

    private val SIDE_SEPARATOR = Regex("(?:->|\u2192|=)")

    /**
     * @throws ChemistryException when the equation is malformed or has no
     *   positive whole-number balance.
     */
    fun balance(input: String): BalancedEquation {
        val sides = input.split(SIDE_SEPARATOR)
        if (sides.size != 2) {
            throw ChemistryException("Use \u2192, -> or = between the two sides")
        }
        val left = splitSide(sides[0])
        val right = splitSide(sides[1])
        if (left.isEmpty() || right.isEmpty()) {
            throw ChemistryException("Both sides must contain at least one compound")
        }

        val formulas = left + right
        val parsed = formulas.map { FormulaParser.parse(it) }
        val elements = LinkedHashSet<String>().apply {
            parsed.forEach { addAll(it.keys) }
        }.toList()

        val rows = elements.size
        val cols = formulas.size
        val matrix = Array(rows) { r ->
            Array(cols) { c ->
                val count = parsed[c][elements[r]] ?: 0
                val signed = count * (if (c < left.size) 1 else -1)
                Rational.of(BigInteger.valueOf(signed.toLong()))
            }
        }

        val reduced = Array(rows) { matrix[it].copyOf() }
        val pivotColumns = mutableListOf<Int>()
        var pivotRow = 0

        for (c in 0 until cols) {
            if (pivotRow >= rows) break
            var candidate = pivotRow
            while (candidate < rows && reduced[candidate][c].isZero()) candidate++
            if (candidate == rows) continue

            val swap = reduced[candidate]
            reduced[candidate] = reduced[pivotRow]
            reduced[pivotRow] = swap

            val pivot = reduced[pivotRow][c]
            for (j in c until cols) reduced[pivotRow][j] = reduced[pivotRow][j].div(pivot)

            for (i in 0 until rows) {
                if (i != pivotRow && !reduced[i][c].isZero()) {
                    val factor = reduced[i][c]
                    for (j in c until cols) {
                        reduced[i][j] = reduced[i][j].sub(factor.mul(reduced[pivotRow][j]))
                    }
                }
            }
            pivotColumns.add(c)
            pivotRow++
        }

        val freeColumns = (0 until cols).filterNot { it in pivotColumns }
        if (freeColumns.isEmpty()) {
            throw ChemistryException("No non-zero coefficient solution found")
        }

        val vector = MutableList(cols) { Rational.ZERO }
        vector[freeColumns.last()] = Rational.ONE
        for (i in pivotColumns.indices.reversed()) {
            val pc = pivotColumns[i]
            var sum = Rational.ZERO
            for (j in pc + 1 until cols) sum = sum.add(reduced[i][j].mul(vector[j]))
            vector[pc] = Rational.ZERO.sub(sum)
        }

        // Scale the rational solution up to the smallest whole-number ratio.
        var denominator = BigInteger.ONE
        for (x in vector) denominator = denominator * x.den / denominator.gcd(x.den)

        var integers = vector.map { it.num * (denominator / it.den) }
        var common = integers.reduce { a, b -> a.gcd(b) }
        if (common.signum() == 0) throw ChemistryException("Could not determine coefficients")

        integers = integers.map { it / common }
        if (integers.any { it.signum() < 0 }) integers = integers.map { it.negate() }
        if (integers.any { it.signum() <= 0 }) {
            throw ChemistryException("This equation does not have a positive whole-number balance")
        }

        return BalancedEquation(
            left = left,
            right = right,
            coefficients = integers.map { it.toInt() }
        )
    }

    /** Builds the full step-by-step, teacher-style walkthrough for [input]. */
    fun walkthrough(input: String): BalanceWalkthrough {
        val balanced = balance(input)
        val allFormulas = balanced.left + balanced.right
        val coefficients = balanced.coefficients
        val leftCoefficients = balanced.leftCoefficients
        val rightCoefficients = balanced.rightCoefficients

        val beforeLeft = atomCount(balanced.left, balanced.left.map { 1 })
        val beforeRight = atomCount(balanced.right, balanced.right.map { 1 })
        val afterLeft = atomCount(balanced.left, leftCoefficients)
        val afterRight = atomCount(balanced.right, rightCoefficients)

        val elements = LinkedHashSet<String>().apply {
            addAll(beforeLeft.keys)
            addAll(beforeRight.keys)
        }.toList()

        val atomCounts = elements.map { e ->
            AtomCountRow(
                element = e,
                beforeLeft = beforeLeft[e] ?: 0,
                beforeRight = beforeRight[e] ?: 0,
                afterLeft = afterLeft[e] ?: 0,
                afterRight = afterRight[e] ?: 0
            )
        }

        val teacherNotes = mutableListOf<String>()
        teacherNotes += "First, identify what is allowed to change. We never change the small " +
            "subscripts inside a formula \u2014 a subscript is part of the chemical identity of the " +
            "substance. We only place whole-number coefficients in front of formulas to change how " +
            "many particles or formula units take part."
        teacherNotes += "Next, read every formula. For each substance the app counts the atoms " +
            "represented by its symbols and subscripts. For example, Fe contains 1 Fe atom because " +
            "there is no subscript, O2 contains 2 oxygen atoms, and Fe2O3 contains 2 Fe atoms and 3 O " +
            "atoms. The same rule is applied to every formula in your equation."

        val mismatched = elements.filter { (beforeLeft[it] ?: 0) != (beforeRight[it] ?: 0) }
        if (mismatched.isNotEmpty()) {
            teacherNotes += "Now compare the two sides. Before balancing, " +
                mismatched.joinToString("; ") { e ->
                    "$e has ${beforeLeft[e] ?: 0} atom(s) on the left and ${beforeRight[e] ?: 0} on the right"
                } +
                ". Because atoms cannot simply appear or disappear, the numbers must be made equal " +
                "by changing coefficients."

            for (e in elements) {
                val l = beforeLeft[e] ?: 0
                val r = beforeRight[e] ?: 0
                if (l == r) {
                    teacherNotes += "$e is already balanced. There are $l $e atom(s) on each side " +
                        "before coefficient changes, so we do not need to use $e to determine a new " +
                        "coefficient."
                    continue
                }
                val target = afterLeft[e] ?: afterRight[e] ?: 0
                val involved = mutableListOf<String>()
                balanced.left.forEachIndexed { i, f ->
                    val n = FormulaParser.parse(f)[e] ?: 0
                    if (n != 0) {
                        involved += "On the left, $f contributes $n $e atom(s) per formula unit, so its " +
                            "coefficient is ${leftCoefficients[i]}; that gives ${leftCoefficients[i]} \u00d7 $n = " +
                            "${leftCoefficients[i] * n} $e atoms."
                    }
                }
                balanced.right.forEachIndexed { i, f ->
                    val n = FormulaParser.parse(f)[e] ?: 0
                    if (n != 0) {
                        involved += "On the right, $f contributes $n $e atom(s) per formula unit, so its " +
                            "coefficient is ${rightCoefficients[i]}; that gives ${rightCoefficients[i]} \u00d7 $n = " +
                            "${rightCoefficients[i] * n} $e atoms."
                    }
                }
                teacherNotes += "Balance $e carefully. We need the same total number of $e atoms on both " +
                    "sides. The final balanced total is $target. ${involved.joinToString(" ")} This is why " +
                    "the coefficient changes the total without changing the formula itself."
            }

            val gcdAll = coefficients.reduce { a, b -> gcd(a, b) }
            teacherNotes += "Finally, reduce the ratio if possible. The coefficients found are " +
                "${coefficients.joinToString(", ")}. Their greatest common divisor is $gcdAll. " +
                if (gcdAll == 1) {
                    "They are already in the smallest whole-number ratio, so no further reduction is needed."
                } else {
                    "All coefficients share a common factor, so divide every coefficient by $gcdAll to " +
                        "obtain the smallest whole-number ratio."
                }
        } else {
            teacherNotes += "No coefficient is needed. Every element already has the same atom count on " +
                "both sides. The equation is therefore balanced as written."
        }

        val choices = allFormulas.mapIndexed { i, f ->
            if (coefficients[i] == 1) f else "${coefficients[i]}$f"
        }.joinToString(" + ")

        val partsLabel = allFormulas.mapIndexed { i, f ->
            "${if (i < balanced.left.size) "L" else "R"}: $f"
        }.joinToString(" \u2022 ")

        val verification = elements.map { e ->
            "${afterLeft[e] ?: 0} atom(s) of $e on the left = ${afterRight[e] ?: 0} atom(s) of $e on the right"
        }

        return BalanceWalkthrough(
            originalEquation = input,
            balancedEquation = balanced.formatted(),
            partsLabel = partsLabel,
            atomCounts = atomCounts,
            teacherNotes = teacherNotes,
            coefficientChoices = choices,
            verification = verification
        )
    }

    /** Sums atom counts across [formulas], multiplying each by its coefficient. */
    fun atomCount(formulas: List<String>, coefficients: List<Int>): Map<String, Int> {
        val totals = LinkedHashMap<String, Int>()
        formulas.forEachIndexed { i, f ->
            val c = coefficients.getOrElse(i) { 1 }
            FormulaParser.parse(f).forEach { (element, count) ->
                totals[element] = (totals[element] ?: 0) + count * c
            }
        }
        return totals
    }

    private fun splitSide(side: String): List<String> =
        side.split("+").map { it.trim() }.filter { it.isNotEmpty() }

    private fun gcd(a: Int, b: Int): Int {
        var x = if (a < 0) -a else a
        var y = if (b < 0) -b else b
        while (y != 0) {
            val t = x % y
            x = y
            y = t
        }
        return x
    }
}
