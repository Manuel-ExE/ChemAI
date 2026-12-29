package com.chemai.learn.chem

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class ExpressionCalculatorTest {

    @Test
    fun respectsOperatorPrecedence() {
        assertEquals(14.0, ExpressionCalculator().evaluate("2+3*4"), 1e-9)
    }

    @Test
    fun supportsParentheses() {
        assertEquals(20.0, ExpressionCalculator().evaluate("(2+3)*4"), 1e-9)
    }

    @Test
    fun supportsPower() {
        assertEquals(1024.0, ExpressionCalculator().evaluate("2^10"), 1e-9)
    }

    @Test
    fun supportsRightAssociativePower() {
        assertEquals(512.0, ExpressionCalculator().evaluate("2^3^2"), 1e-9)
    }

    @Test
    fun supportsFactorial() {
        assertEquals(120.0, ExpressionCalculator().evaluate("5!"), 1e-9)
    }

    @Test
    fun supportsUnaryMinus() {
        assertEquals(2.0, ExpressionCalculator().evaluate("-3+5"), 1e-9)
    }

    @Test
    fun supportsFunctions() {
        assertEquals(4.0, ExpressionCalculator().evaluate("sqrt(16)"), 1e-9)
        assertEquals(2.0, ExpressionCalculator().evaluate("log(100)"), 1e-9)
    }

    @Test
    fun honoursDegreeMode() {
        val calc = ExpressionCalculator().apply { degrees = true }
        assertEquals(0.5, calc.evaluate("sin(30)"), 1e-9)
    }

    @Test
    fun honoursRadianMode() {
        val calc = ExpressionCalculator().apply { degrees = false }
        assertEquals(1.0, calc.evaluate("sin(PI/2)"), 1e-9)
    }

    @Test
    fun remembersAnswer() {
        val calc = ExpressionCalculator()
        calc.evaluate("2+2")
        assertEquals(8.0, calc.evaluate("ANS*2"), 1e-9)
    }

    @Test
    fun rejectsMissingClosingParenthesis() {
        assertThrows(ChemistryException::class.java) { ExpressionCalculator().evaluate("(2+3") }
    }

    @Test
    fun rejectsIncompleteExpression() {
        assertThrows(ChemistryException::class.java) { ExpressionCalculator().evaluate("2+") }
    }

    @Test
    fun rejectsDivisionByZeroResult() {
        assertThrows(ChemistryException::class.java) { ExpressionCalculator().evaluate("10/0") }
    }

    @Test
    fun rejectsUnknownName() {
        assertThrows(ChemistryException::class.java) { ExpressionCalculator().evaluate("foo(1)") }
    }
}
