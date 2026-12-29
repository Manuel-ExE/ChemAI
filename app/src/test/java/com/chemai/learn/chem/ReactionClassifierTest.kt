package com.chemai.learn.chem

import org.junit.Assert.assertEquals
import org.junit.Test

class ReactionClassifierTest {

    @Test
    fun classifiesSynthesis() {
        assertEquals("Synthesis / combination", ReactionClassifier.classify("H2 + O2 -> H2O").name)
    }

    @Test
    fun classifiesDecomposition() {
        assertEquals("Decomposition", ReactionClassifier.classify("CaCO3 -> CaO + CO2").name)
    }

    @Test
    fun classifiesNeutralisation() {
        assertEquals(
            "Acid\u2013base neutralization",
            ReactionClassifier.classify("HCl + NaOH -> NaCl + H2O").name
        )
    }

    @Test
    fun classifiesSingleDisplacementWithElementProduct() {
        // Zn + CuSO4 -> ZnSO4 + Cu : both sides contain an uncombined element.
        assertEquals(
            "Single displacement",
            ReactionClassifier.classify("Zn + CuSO4 -> ZnSO4 + Cu").name
        )
    }

    @Test
    fun reportsUnknownForIncompleteInput() {
        assertEquals("Unknown", ReactionClassifier.classify("H2 + O2").name)
    }
}
