package com.chemai.learn.chem

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class MolarMassTest {

    @Test
    fun computesWater() {
        val result = MolarMass.calculate("H2O")
        assertEquals(18.015, result.total, 0.001)
        assertEquals("18.015 g/mol", result.formattedTotal())
    }

    @Test
    fun computesCarbonDioxide() {
        assertEquals(44.009, MolarMass.calculate("CO2").total, 0.001)
    }

    @Test
    fun computesGlucose() {
        // 6(12.011) + 12(1.008) + 6(15.999) = 180.156
        assertEquals(180.156, MolarMass.calculate("C6H12O6").total, 0.001)
    }

    @Test
    fun reportsPerElementBreakdown() {
        val result = MolarMass.calculate("H2O")
        assertEquals(2, result.contributions.size)
        assertEquals("H", result.contributions[0].element)
        assertEquals(2 * 1.008, result.contributions[0].subtotal, 0.001)
    }

    @Test
    fun rejectsUnknownElement() {
        assertThrows(ChemistryException::class.java) { MolarMass.calculate("H2Q") }
    }

    @Test
    fun rejectsEmptyFormula() {
        assertThrows(ChemistryException::class.java) { MolarMass.calculate("") }
    }

    @Test
    fun validatesBracketedFormula() {
        // Ca(OH)2 = 40.078 + 2(15.999 + 1.008) = 74.093
        val result = MolarMass.calculate("Ca(OH)2")
        assertTrue(result.total > 74.0 && result.total < 74.2)
    }
}
