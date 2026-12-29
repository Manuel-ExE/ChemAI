package com.chemai.learn.chem

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class FormulaParserTest {

    @Test
    fun parsesSimpleFormula() {
        assertEquals(mapOf("H" to 2, "O" to 1), FormulaParser.parse("H2O"))
    }

    @Test
    fun treatsMissingSubscriptAsOne() {
        assertEquals(mapOf("Na" to 1, "Cl" to 1), FormulaParser.parse("NaCl"))
    }

    @Test
    fun parsesBrackets() {
        assertEquals(mapOf("Ca" to 1, "O" to 2, "H" to 2), FormulaParser.parse("Ca(OH)2"))
    }

    @Test
    fun parsesNestedSubscriptAfterBracket() {
        assertEquals(mapOf("Fe" to 2, "S" to 3, "O" to 12), FormulaParser.parse("Fe2(SO4)3"))
    }

    @Test
    fun parsesRepeatedPolyatomicGroup() {
        assertEquals(mapOf("N" to 2, "H" to 8, "S" to 1, "O" to 4), FormulaParser.parse("(NH4)2SO4"))
    }

    @Test
    fun ignoresWhitespace() {
        assertEquals(mapOf("C" to 6, "H" to 12, "O" to 6), FormulaParser.parse(" C6 H12 O6 "))
    }

    @Test
    fun rejectsEmptyFormula() {
        assertThrows(ChemistryException::class.java) { FormulaParser.parse("") }
    }

    @Test
    fun rejectsUnbalancedBrackets() {
        assertThrows(ChemistryException::class.java) { FormulaParser.parse("Ca(OH2") }
    }
}
