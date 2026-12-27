package com.chemai.learn.chem

/**
 * Scientific expression calculator. Direct port of the original ChemAI
 * `calcTokenize()` + `calcEvaluateExpression()` (shunting-yard to RPN).
 *
 * Supports `+ - * / ^ %`, postfix factorial `!`, unary minus, parentheses,
 * the constants PI / E / ANS and the functions SIN COS TAN LOG LN SQRT ABS
 * ASIN ACOS ATAN EXP. Trigonometry honours the [degrees] toggle.
 */
class ExpressionCalculator {

    var degrees: Boolean = true
    var answer: Double = 0.0
        private set

    /** Number of tokens the last successful evaluation consumed (for ANS display). */
    var lastExpression: String = ""
        private set

    private sealed interface Raw {
        data class Num(val text: String) : Raw
        data class Name(val value: String) : Raw
        data class Op(val value: Char) : Raw
    }

    /**
     * @throws ChemistryException on malformed input or a non-finite result.
     */
    fun evaluate(expression: String): Double {
        val tokens = tokenize(expression)
        val rpn = toRpn(tokens)
        val result = evalRpn(rpn)
        if (!result.isFinite()) throw ChemistryException("Check the expression and values")
        answer = result
        lastExpression = expression
        return result
    }

    private fun tokenize(input: String): List<Raw> {
        val s = input
            .replace(Regex("\\s+"), "")
            .replace("\u00d7", "*")
            .replace("\u00f7", "/")
            .replace("\u2212", "-")
            .replace("\u03c0", "PI")
        val tokens = mutableListOf<Raw>()
        var i = 0
        while (i < s.length) {
            val c = s[i]
            when {
                c in '0'..'9' || c == '.' -> {
                    val match = NUMBER.find(s.substring(i))
                        ?: throw ChemistryException("Invalid number")
                    tokens += Raw.Num(match.value)
                    i += match.value.length
                }
                c.isLetter() -> {
                    val name = NAME.find(s.substring(i))!!.value.uppercase()
                    tokens += Raw.Name(name)
                    i += name.length
                }
                c in "+-*/^%!,()" -> {
                    tokens += Raw.Op(c)
                    i++
                }
                else -> throw ChemistryException("Unsupported symbol: $c")
            }
        }
        return tokens
    }

    private fun toRpn(tokens: List<Raw>): List<Any> {
        val output = mutableListOf<Any>()   // Double, or String for functions/operators
        val ops = ArrayDeque<String>()
        var prev: String? = null
        for (token in tokens) {
            when (token) {
                is Raw.Num -> {
                    output += token.text.toDouble()
                    prev = "val"
                }
                is Raw.Name -> {
                    val n = token.value
                    when {
                        n == "PI" -> { output += Math.PI; prev = "val" }
                        n == "E" -> { output += Math.E; prev = "val" }
                        n == "ANS" -> { output += answer; prev = "val" }
                        n in FUNCTIONS -> { ops.addLast(n); prev = "func" }
                        else -> throw ChemistryException("Unknown function or name: $n")
                    }
                }
                is Raw.Op -> prev = handleOperator(token.value, output, ops, prev)
            }
        }
        while (ops.isNotEmpty()) {
            val top = ops.removeLast()
            if (top == "(") throw ChemistryException("Mismatched parentheses")
            output += top
        }
        return output
    }

    private fun handleOperator(
        value: Char,
        output: MutableList<Any>,
        ops: ArrayDeque<String>,
        prevIn: String?
    ): String {
        var prev = prevIn
        when (value) {
            '(' -> {
                ops.addLast("(")
                prev = "("
            }
            ')' -> {
                while (ops.isNotEmpty() && ops.last() != "(") output += ops.removeLast()
                if (ops.isEmpty()) throw ChemistryException("Mismatched parentheses")
                ops.removeLast()
                if (ops.isNotEmpty() && ops.last() in FUNCTIONS) output += ops.removeLast()
                prev = "val"
            }
            '!' -> {
                output += "!"
                prev = "val"
            }
            else -> {
                var op = value.toString()
                if (op == "-" && (prev == null || prev == "(" || prev == "op" || prev == "func")) {
                    op = "u-"
                }
                while (ops.isNotEmpty() && ops.last() != "(") {
                    val top = ops.last()
                    if (top in FUNCTIONS && op != "u-") break
                    val topPrec = PRECEDENCE[top] ?: break
                    val opPrec = PRECEDENCE.getValue(op)
                    val shouldPop = if (op in RIGHT_ASSOCIATIVE) opPrec < topPrec else opPrec <= topPrec
                    if (!shouldPop) break
                    output += ops.removeLast()
                }
                ops.addLast(op)
                prev = "op"
            }
        }
        return prev
    }

    private fun evalRpn(items: List<Any>): Double {
        val stack = ArrayDeque<Double>()
        for (item in items) {
            if (item is Double) {
                stack.addLast(item)
                continue
            }
            val name = item as String
            when {
                name in FUNCTIONS -> {
                    val a = stack.removeLastOrNull() ?: throw ChemistryException("Missing value")
                    stack.addLast(applyFunction(name, a))
                }
                name == "!" -> {
                    val a = stack.removeLastOrNull() ?: throw ChemistryException("Missing value")
                    stack.addLast(factorial(a))
                }
                name == "u-" -> {
                    val a = stack.removeLastOrNull() ?: throw ChemistryException("Missing value")
                    stack.addLast(-a)
                }
                else -> {
                    val b = stack.removeLastOrNull()
                    val a = stack.removeLastOrNull()
                    if (a == null || b == null) throw ChemistryException("Incomplete expression")
                    stack.addLast(applyOperator(name, a, b))
                }
            }
        }
        if (stack.size != 1) throw ChemistryException("Check the expression and values")
        return stack.last()
    }

    private fun applyFunction(name: String, a: Double): Double {
        val radians = if (degrees) a * Math.PI / 180.0 else a
        return when (name) {
            "SIN" -> Math.sin(radians)
            "COS" -> Math.cos(radians)
            "TAN" -> Math.tan(radians)
            "LOG" -> Math.log10(a)
            "LN" -> Math.log(a)
            "SQRT" -> Math.sqrt(a)
            "ABS" -> Math.abs(a)
            "ASIN" -> if (degrees) Math.asin(a) * 180.0 / Math.PI else Math.asin(a)
            "ACOS" -> if (degrees) Math.acos(a) * 180.0 / Math.PI else Math.acos(a)
            "ATAN" -> if (degrees) Math.atan(a) * 180.0 / Math.PI else Math.atan(a)
            "EXP" -> Math.exp(a)
            else -> throw ChemistryException("Unknown function: $name")
        }
    }

    private fun applyOperator(op: String, a: Double, b: Double): Double = when (op) {
        "+" -> a + b
        "-" -> a - b
        "*" -> a * b
        "/" -> a / b
        "%" -> a % b
        "^" -> Math.pow(a, b)
        else -> throw ChemistryException("Unknown operator: $op")
    }

    private fun factorial(n: Double): Double {
        if (n < 0 || n > 170 || Math.floor(n) != n) {
            throw ChemistryException("Factorial needs a whole number from 0 to 170")
        }
        var result = 1.0
        var i = 2
        while (i <= n.toInt()) {
            result *= i
            i++
        }
        return result
    }

    companion object {
        private val NUMBER = Regex("^(?:\\d+(?:\\.\\d*)?|\\.\\d+)(?:[eE][+-]?\\d+)?")
        private val NAME = Regex("^[A-Za-z]+")

        val FUNCTIONS = setOf(
            "SIN", "COS", "TAN", "LOG", "LN", "SQRT", "ABS", "ASIN", "ACOS", "ATAN", "EXP"
        )
        private val PRECEDENCE = mapOf(
            "u-" to 5, "!" to 6, "^" to 4, "*" to 3, "/" to 3, "%" to 3, "+" to 2, "-" to 2
        )
        private val RIGHT_ASSOCIATIVE = setOf("u-", "^")
    }
}
