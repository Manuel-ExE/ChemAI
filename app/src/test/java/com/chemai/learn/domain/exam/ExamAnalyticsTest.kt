package com.chemai.learn.domain.exam

import com.chemai.learn.domain.mastery.MasteryLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Guards the pure examination analytics: accuracy, coverage, the blended
 * readiness score, the per-level breakdown and the weakest-topic ordering.
 */
class ExamAnalyticsTest {

    private fun record(key: String, level: String, correct: Int, total: Int) =
        AttemptRecord(contentKey = key, level = level, correct = correct, total = total)

    @Test
    fun emptyInputProducesNoReadiness() {
        val result = ExamAnalytics.compute(emptyList(), 40)
        assertEquals(0, result.attempts)
        assertEquals(0, result.questionsAnswered)
        assertEquals(0.0, result.accuracy, 0.0001)
        assertEquals(0.0, result.coverage, 0.0001)
        assertEquals(0.0, result.readiness, 0.0001)
        assertEquals(MasteryLevel.NOT_STARTED, result.readinessLevel)
    }

    @Test
    fun accuracyIsPooledAcrossAllAttempts() {
        val result = ExamAnalytics.compute(
            listOf(
                record("mole", "SS1", correct = 3, total = 4),
                record("mole", "SS1", correct = 1, total = 4)
            ),
            40
        )
        assertEquals(2, result.attempts)
        assertEquals(8, result.questionsAnswered)
        assertEquals(4, result.correct)
        assertEquals(0.5, result.accuracy, 0.0001)
    }

    @Test
    fun readinessBlendsAccuracyAndCoverage() {
        // Two distinct keys covered out of a target of 40 → coverage = 2 / 40.
        val result = ExamAnalytics.compute(
            listOf(
                record("mole", "SS1", correct = 2, total = 2),
                record("gas", "SS2", correct = 2, total = 2)
            ),
            coverageTarget = 40
        )
        val expectedCoverage = 2.0 / 40.0
        assertEquals(expectedCoverage, result.coverage, 0.0001)
        val expectedReadiness = 0.7 * 1.0 + 0.3 * expectedCoverage
        assertEquals(expectedReadiness, result.readiness, 0.0001)
    }

    @Test
    fun coverageIsCappedAtOne() {
        val records = (1..60).map { record("key$it", "SS1", correct = 1, total = 1) }
        val result = ExamAnalytics.compute(records, 40)
        assertEquals(1.0, result.coverage, 0.0001)
    }

    @Test
    fun byLevelAggregatesWithinEachClass() {
        val result = ExamAnalytics.compute(
            listOf(
                record("mole", "SS1", correct = 1, total = 2),
                record("gas", "SS1", correct = 3, total = 4),
                record("organic", "SS3", correct = 1, total = 1)
            ),
            40
        )
        val ss1 = result.byLevel.first { it.level == "SS1" }
        assertEquals(4, ss1.correct)
        assertEquals(6, ss1.total)
        assertEquals(4.0 / 6.0, ss1.accuracy, 0.0001)
        val ss3 = result.byLevel.first { it.level == "SS3" }
        assertEquals(1.0, ss3.accuracy, 0.0001)
    }

    @Test
    fun weakestTopicsAreOrderedByAscendingAccuracy() {
        val result = ExamAnalytics.compute(
            listOf(
                record("a", "SS1", correct = 1, total = 4), // 25%
                record("b", "SS1", correct = 3, total = 4), // 75%
                record("c", "SS1", correct = 0, total = 4)  // 0%
            ),
            40
        )
        val order = result.weakest.map { it.key }
        assertEquals(listOf("c", "a", "b"), order)
    }

    @Test
    fun weakestIsLimitedToFiveTopicsAndLabelled() {
        val records = (1..10).map { record("key$it", "SS2", correct = it, total = 20) }
        val result = ExamAnalytics.compute(records, 40) { key -> "Topic $key" }
        assertEquals(5, result.weakest.size)
        assertTrue(result.weakest.all { it.label.startsWith("Topic ") })
    }
}
