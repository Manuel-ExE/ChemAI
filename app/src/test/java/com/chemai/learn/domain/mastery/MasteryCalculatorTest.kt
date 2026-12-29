package com.chemai.learn.domain.mastery

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Mastery must reflect *demonstrated* performance. Opening a lesson alone can
 * never push a topic past the LEARNING band.
 */
class MasteryCalculatorTest {

    @Test
    fun nothingDoneIsNotStarted() {
        val input = MasteryInput(lessonCompleted = false)
        assertEquals(0.0, MasteryCalculator.score(input), 1e-9)
        assertEquals(MasteryLevel.NOT_STARTED, MasteryCalculator.levelFor(input))
    }

    @Test
    fun openingALessonAloneStaysInLearning() {
        val input = MasteryInput(lessonCompleted = true)
        val level = MasteryCalculator.levelFor(input)
        assertEquals(MasteryLevel.LEARNING, level)
        assertTrue("lesson alone must not exceed LEARNING", level.ordinal <= MasteryLevel.LEARNING.ordinal)
    }

    @Test
    fun strongQuizAndCardEvidenceReachesMastered() {
        val input = MasteryInput(
            lessonCompleted = true,
            quizCorrect = 5,
            quizTotal = 5,
            cardsReviewed = 8,
            cardsCorrect = 8
        )
        assertEquals(1.0, MasteryCalculator.score(input), 1e-9)
        assertEquals(MasteryLevel.MASTERED, MasteryCalculator.levelFor(input))
    }

    @Test
    fun weakQuizPerformanceStaysLow() {
        val input = MasteryInput(lessonCompleted = true, quizCorrect = 1, quizTotal = 5)
        val level = MasteryCalculator.levelFor(input)
        assertEquals(MasteryLevel.LEARNING, level)
    }

    @Test
    fun partialEvidenceLandsInMiddleBands() {
        assertEquals(MasteryLevel.LEARNING, MasteryCalculator.level(0.34))
        assertEquals(MasteryLevel.FAMILIAR, MasteryCalculator.level(0.35))
        assertEquals(MasteryLevel.PROFICIENT, MasteryCalculator.level(0.60))
        assertEquals(MasteryLevel.MASTERED, MasteryCalculator.level(0.85))
    }

    @Test
    fun confidenceRisesWithEvidenceVolume() {
        // A single correct answer must not look like a full mastery signal.
        val oneOfOne = MasteryInput(lessonCompleted = true, quizCorrect = 1, quizTotal = 1)
        val fiveOfFive = MasteryInput(lessonCompleted = true, quizCorrect = 5, quizTotal = 5)
        assertTrue(MasteryCalculator.score(oneOfOne) < MasteryCalculator.score(fiveOfFive))
    }

    @Test
    fun scoreIsClampedToOne() {
        val input = MasteryInput(true, 100, 100, 100, 100)
        assertTrue(MasteryCalculator.score(input) <= 1.0)
    }
}
