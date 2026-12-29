package com.chemai.learn.chem

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class EquationBalancerTest {

    @Test
    fun balancesWaterFormation() {
        val result = EquationBalancer.balance("H2 + O2 -> H2O")
        assertEquals(listOf(2, 1, 2), result.coefficients)
        assertEquals("2H2 + O2 \u2192 2H2O", result.formatted())
    }

    @Test
    fun balancesRusting() {
        val result = EquationBalancer.balance("Fe + O2 -> Fe2O3")
        assertEquals(listOf(4, 3, 2), result.coefficients)
    }

    @Test
    fun balancesPropaneCombustion() {
        val result = EquationBalancer.balance("C3H8 + O2 -> CO2 + H2O")
        assertEquals(listOf(1, 5, 3, 4), result.coefficients)
    }

    @Test
    fun balancesDecompositionOfPotassiumChlorate() {
        val result = EquationBalancer.balance("KClO3 -> KCl + O2")
        assertEquals(listOf(2, 2, 3), result.coefficients)
    }

    @Test
    fun acceptsUnicodeArrowAndEquals() {
        assertEquals(listOf(2, 1, 2), EquationBalancer.balance("H2 + O2 \u2192 H2O").coefficients)
        assertEquals(listOf(2, 1, 2), EquationBalancer.balance("H2 + O2 = H2O").coefficients)
    }

    @Test
    fun keepsAlreadyBalancedEquation() {
        val result = EquationBalancer.balance("AgNO3 + NaCl -> AgCl + NaNO3")
        assertEquals(listOf(1, 1, 1, 1), result.coefficients)
    }

    @Test
    fun balancesComplexRedox() {
        // KMnO4 + HCl -> KCl + MnCl2 + H2O + Cl2
        val result = EquationBalancer.balance("KMnO4 + HCl -> KCl + MnCl2 + H2O + Cl2")
        assertEquals(listOf(2, 16, 2, 2, 8, 5), result.coefficients)
    }

    @Test
    fun conservationHoldsAfterBalancing() {
        val result = EquationBalancer.balance("C3H8 + O2 -> CO2 + H2O")
        val left = EquationBalancer.atomCount(result.left, result.leftCoefficients)
        val right = EquationBalancer.atomCount(result.right, result.rightCoefficients)
        assertEquals(left, right)
    }

    @Test
    fun rejectsMissingSeparator() {
        assertThrows(ChemistryException::class.java) { EquationBalancer.balance("H2 + O2 H2O") }
    }

    @Test
    fun rejectsEmptySide() {
        assertThrows(ChemistryException::class.java) { EquationBalancer.balance(" -> H2O") }
    }

    @Test
    fun rejectsNonBalanceableEquation() {
        // A single element appearing on only one side can never balance.
        assertThrows(ChemistryException::class.java) { EquationBalancer.balance("H2 + O2 -> H2O + Na") }
    }

    @Test
    fun walkthroughProducesAllSections() {
        val walkthrough = EquationBalancer.walkthrough("H2 + O2 -> H2O")
        assertTrue(walkthrough.teacherNotes.size >= 3)
        assertEquals(2, walkthrough.atomCounts.size) // H and O
        assertTrue(walkthrough.verification.isNotEmpty())
    }
}
