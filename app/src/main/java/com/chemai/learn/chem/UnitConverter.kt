package com.chemai.learn.chem

import java.util.Locale

/**
 * Unit converter. Port of the original ChemAI `buildUnits()` table and
 * `convertUnit()` logic.
 *
 * Every category stores the factor that converts one unit into the category's
 * base unit. Temperature is handled specially because it is affine rather than
 * purely multiplicative.
 */
object UnitConverter {

    data class Category(val name: String, val units: Map<String, Double>)

    val categories: List<Category> = listOf(
        Category("Mass", linkedMapOf("mg" to 1e-6, "g" to 1e-3, "kg" to 1.0, "tonne" to 1000.0)),
        Category("Volume", linkedMapOf("mL" to 1e-6, "L" to 1e-3, "m\u00b3" to 1.0)),
        Category("Amount", linkedMapOf("\u00b5mol" to 1e-6, "mmol" to 1e-3, "mol" to 1.0)),
        Category(
            "Pressure",
            linkedMapOf("Pa" to 1.0, "kPa" to 1000.0, "bar" to 100000.0, "atm" to 101325.0, "mmHg" to 133.322)
        ),
        Category("Length", linkedMapOf("mm" to 0.001, "cm" to 0.01, "m" to 1.0, "km" to 1000.0)),
        Category(
            "Energy",
            linkedMapOf("J" to 1.0, "kJ" to 1000.0, "cal" to 4.184, "kcal" to 4184.0, "Wh" to 3600.0, "kWh" to 3600000.0)
        ),
        Category("Power", linkedMapOf("W" to 1.0, "kW" to 1000.0, "MW" to 1000000.0)),
        Category("Force", linkedMapOf("N" to 1.0, "kN" to 1000.0)),
        Category("Area", linkedMapOf("cm\u00b2" to 0.0001, "m\u00b2" to 1.0, "km\u00b2" to 1000000.0)),
        Category("Frequency", linkedMapOf("Hz" to 1.0, "kHz" to 1000.0, "MHz" to 1000000.0)),
        Category("Concentration", linkedMapOf("mol/L" to 1.0, "mmol/L" to 0.001, "mol/m\u00b3" to 1000.0)),
        Category("Density", linkedMapOf("g/mL" to 1.0, "kg/m\u00b3" to 1000.0, "g/L" to 1000.0)),
        Category("Time", linkedMapOf("s" to 1.0, "min" to 60.0, "h" to 3600.0)),
        Category("Temperature", linkedMapOf("\u00b0C" to 1.0, "K" to 1.0, "\u00b0F" to 1.0))
    )

    private val byName: Map<String, Category> = categories.associateBy { it.name }

    val categoryNames: List<String> = categories.map { it.name }

    fun unitsOf(category: String): List<String> =
        byName[category]?.units?.keys?.toList() ?: emptyList()

    /**
     * Converts [value] from one unit to another within the same category.
     *
     * @throws ChemistryException when the categories differ or a unit is unknown.
     */
    fun convert(value: Double, fromCategory: String, fromUnit: String, toCategory: String, toUnit: String): Double {
        if (fromCategory != toCategory) {
            throw ChemistryException("Choose units from the same category.")
        }
        if (fromCategory == "Temperature") {
            val celsius = when (fromUnit) {
                "K" -> value - 273.15
                "\u00b0F" -> (value - 32) * 5.0 / 9.0
                else -> value
            }
            return when (toUnit) {
                "K" -> celsius + 273.15
                "\u00b0F" -> celsius * 9.0 / 5.0 + 32
                else -> celsius
            }
        }
        val category = byName[fromCategory] ?: throw ChemistryException("Unknown unit category: $fromCategory")
        val from = category.units[fromUnit] ?: throw ChemistryException("Unknown unit: $fromUnit")
        val to = category.units[toUnit] ?: throw ChemistryException("Unknown unit: $toUnit")
        return value * from / to
    }

    /** Formats a result with up to [maxDecimals] decimals, trimming trailing zeros. */
    fun format(value: Double, maxDecimals: Int = 6): String {
        val rounded = String.format(Locale.US, "%.${maxDecimals}f", value)
        return if ('.' in rounded) rounded.trimEnd('0').trimEnd('.') else rounded
    }
}
