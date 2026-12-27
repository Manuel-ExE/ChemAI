package com.chemai.learn.chem.content

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Guards the ported educational content: verifies the offline learning tools
 * have complete, self-consistent data (question banks, curriculum, elements).
 */
class ChemistryContentTest {

    @Test
    fun glossaryAndLessonsArePresent() {
        assertTrue(ChemistryContent.glossary.isNotEmpty())
        assertTrue(ChemistryContent.glossary.all { it.term.isNotBlank() && it.definition.isNotBlank() })
        assertTrue(ChemistryContent.lessons.isNotEmpty())
        assertTrue(ChemistryContent.lessons.all { it.title.isNotBlank() && it.workedExample.isNotBlank() })
    }

    @Test
    fun quizBankHasValidAnswers() {
        assertTrue(ChemistryContent.quizBank.isNotEmpty())
        ChemistryContent.quizBank.forEach { question ->
            assertTrue(question.options.size >= 2)
            assertTrue(
                "correctIndex out of range for '${question.question}'",
                question.correctIndex in question.options.indices
            )
        }
    }

    @Test
    fun flashcardsAndReactionsArePresent() {
        assertTrue(ChemistryContent.flashcards.isNotEmpty())
        assertTrue(ChemistryContent.reactions.all { it.balanced.isNotBlank() && it.type.isNotBlank() })
    }

    @Test
    fun curriculumCoversThreeSeniorClasses() {
        assertEquals(listOf("SS1", "SS2", "SS3"), CurriculumNotes.levels)
        assertTrue(CurriculumNotes.topicsFor("SS1", "First Term").isNotEmpty())
        assertTrue(CurriculumNotes.termsFor("SS2").contains("First Term"))
    }

    @Test
    fun lessonForTopicReturnsFullNote() {
        val lesson = CurriculumNotes.lessonFor("Acids")
        assertTrue(lesson.specific.isNotBlank())
        assertTrue(lesson.workedExample.isNotBlank())
        assertTrue(lesson.commonMistakes.isNotBlank())
    }

    @Test
    fun elementDataCoversTheWholePeriodicTable() {
        assertEquals(118, ElementData.elements.size)
        assertTrue(ElementData.atomicMass.containsKey("H"))
        assertTrue(ElementData.bySymbol.containsKey("Fe"))
    }

    @Test
    fun elementReferenceProvidesFactsForKnownElements() {
        val facts = ElementReference.factsFor("Na")
        assertTrue(facts != null)
        assertTrue(facts!!.shells.isNotBlank())
        assertTrue(facts.uses.isNotBlank())
        // Unknown symbols must not crash or fabricate facts.
        assertTrue(ElementReference.factsFor("Xx") == null)
    }

    @Test
    fun formulaReferenceIsPopulated() {
        assertFalse(FormulaReference.builtIn.isEmpty())
        assertTrue(FormulaReference.builtIn.all { it.name.isNotBlank() && it.lines.isNotEmpty() })
    }
}
