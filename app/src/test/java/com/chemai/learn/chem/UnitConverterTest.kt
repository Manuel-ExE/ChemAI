package com.chemai.learn.chem

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class UnitConverterTest {

    @Test
    fun convertsKilogramsToGrams() {
        assertEquals(1000.0, UnitConverter.convert(1.0, "Mass", "kg", "Mass", "g"), 1e-9)
    }

    @Test
    fun convertsLitresToMillilitres() {
        assertEquals(1000.0, UnitConverter.convert(1.0, "Volume", "L", "Volume", "mL"), 1e-9)
    }

    @Test
    fun convertsMolesToMillimoles() {
        assertEquals(1000.0, UnitConverter.convert(1.0, "Amount", "mol", "Amount", "mmol"), 1e-9)
    }

    @Test
    fun convertsCelsiusToKelvin() {
        assertEquals(373.15, UnitConverter.convert(100.0, "Temperature", "\u00b0C", "Temperature", "K"), 1e-9)
    }

    @Test
    fun convertsCelsiusToFahrenheit() {
        assertEquals(32.0, UnitConverter.convert(0.0, "Temperature", "\u00b0C", "Temperature", "\u00b0F"), 1e-9)
        assertEquals(212.0, UnitConverter.convert(100.0, "Temperature", "\u00b0C", "Temperature", "\u00b0F"), 1e-9)
    }

    @Test
    fun convertsAtmospheresToPascals() {
        assertEquals(101325.0, UnitConverter.convert(1.0, "Pressure", "atm", "Pressure", "Pa"), 1e-6)
    }

    @Test
    fun rejectsCrossCategoryConversion() {
        assertThrows(ChemistryException::class.java) {
            UnitConverter.convert(1.0, "Mass", "kg", "Volume", "L")
        }
    }

    @Test
    fun exposesAllCategories() {
        assertTrue(UnitConverter.categoryNames.contains("Temperature"))
        assertTrue(UnitConverter.unitsOf("Energy").contains("kJ"))
    }

    @Test
    fun formatsWithoutTrailingZeros() {
        assertEquals("1000", UnitConverter.format(1000.0))
        assertEquals("373.15", UnitConverter.format(373.15))
    }
}
