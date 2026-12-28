package com.chemai.learn.domain.quiz

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizScorerTest {

    @Test
    fun scoresIndexAlignedAnswers() {
        val outcome = QuizScorer.score(
            selected = listOf(1, 0, 3, 2),
            correctIndices = listOf(1, 2, 3, 2)
        )
        assertEquals(listOf(true, false, true, true), outcome.results)
        assertEquals(3, outcome.correct)
        assertEquals(4, outcome.total)
        assertEquals(0.75, outcome.accuracy, 1e-9)
        assertFalse(outcome.isPerfect)
    }

    @Test
    fun unansweredQuestionsCountAsIncorrect() {
        val outcome = QuizScorer.score(
            selected = listOf(0, null, 2),
            correctIndices = listOf(0, 1, 2)
        )
        assertEquals(2, outcome.correct)
        assertEquals(listOf(1), outcome.incorrectIndices())
    }

    @Test
    fun perfectScoreIsRecognised() {
        val outcome = QuizScorer.score(listOf(0, 1, 2), listOf(0, 1, 2))
        assertTrue(outcome.isPerfect)
        assertEquals(1.0, outcome.accuracy, 1e-9)
        assertTrue(outcome.incorrectIndices().isEmpty())
    }

    @Test
    fun emptyQuizScoresZeroNotPerfect() {
        val outcome = QuizScorer.score(emptyList(), emptyList())
        assertEquals(0, outcome.total)
        assertEquals(0.0, outcome.accuracy, 1e-9)
        assertFalse(outcome.isPerfect)
    }

    @Test
    fun mismatchedLengthsAreRejected() {
        assertThrows(IllegalArgumentException::class.java) {
            QuizScorer.score(listOf(0, 1), listOf(0))
        }
    }
}
