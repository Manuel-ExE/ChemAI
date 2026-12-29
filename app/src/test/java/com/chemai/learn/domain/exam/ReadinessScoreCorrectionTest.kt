package com.chemai.learn.domain.exam

import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import com.chemai.learn.domain.mastery.MasteryLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Stage 6.2-B regression suite for audit finding F-03: readiness was
 * structurally capped because `coverage` divided by a fixed constant (40) that
 * no student could ever reach, so even a perfect student topped out below 100%.
 *
 * These tests pin the corrected contract: coverage uses the *actual* number of
 * reachable content keys, readiness stays within 0–100%, scales proportionately,
 * and reaches 100% for full qualifying progress.
 */
class ReadinessScoreCorrectionTest {

    private fun key(i: Int) = "key$i"

    /** [count] attempts, each on its own distinct key, all with the given result. */
    private fun records(count: Int, correct: Int, total: Int) =
        (1..count).map { AttemptRecord(key(it), "SS1", correct, total) }

    @Test
    fun zeroProgressProducesZeroReadiness() {
        val result = ExamAnalytics.compute(emptyList(), CurriculumCatalog.contentKeyCount)
        assertEquals(0, result.attempts)
        assertEquals(0.0, result.accuracy, 1e-9)
        assertEquals(0.0, result.coverage, 1e-9)
        assertEquals(0.0, result.readiness, 1e-9)
        assertEquals(MasteryLevel.NOT_STARTED, result.readinessLevel)
    }

    @Test
    fun fullQualifyingProgressProducesOneHundredPercent() {
        val target = CurriculumCatalog.contentKeyCount
        val result = ExamAnalytics.compute(records(target, correct = 1, total = 1), target)
        assertEquals(1.0, result.accuracy, 1e-9)
        assertEquals(1.0, result.coverage, 1e-9)
        assertEquals(1.0, result.readiness, 1e-9)
        assertEquals(MasteryLevel.MASTERED, result.readinessLevel)
    }

    @Test
    fun partialProgressIsProportionate() {
        val target = 20
        // Half the keys covered, perfect accuracy → 0.7·1.0 + 0.3·0.5.
        val result = ExamAnalytics.compute(records(10, correct = 1, total = 1), target)
        assertEquals(0.5, result.coverage, 1e-9)
        assertEquals(0.7 * 1.0 + 0.3 * 0.5, result.readiness, 1e-9)
    }

    @Test
    fun previouslyCappedEightyEightPercentScenarioNowReachesOneHundred() {
        // Reproduce audit F-03: 24 reachable keys, a perfect student.
        val reachable = 24
        val perfect = records(reachable, correct = 1, total = 1)

        // Historic behaviour: a fixed target of 40 capped readiness at 0.88.
        assertEquals(0.88, ExamAnalytics.compute(perfect, 40).readiness, 1e-9)

        // Corrected: the target is the reachable-key count → full score.
        assertEquals(1.0, ExamAnalytics.compute(perfect, reachable).readiness, 1e-9)
    }

    @Test
    fun emptyDatasetIsSafeForNonPositiveTargets() {
        listOf(0, -1, -40).forEach { target ->
            val result = ExamAnalytics.compute(emptyList(), target)
            assertEquals(0.0, result.coverage, 1e-9)
            assertEquals(0.0, result.readiness, 1e-9)
        }
    }

    @Test
    fun coverageIsCappedAtOneWhenMoreKeysThanTargetAreAttempted() {
        val result = ExamAnalytics.compute(records(50, correct = 1, total = 1), 10)
        assertEquals(1.0, result.coverage, 1e-9)
        assertEquals(1.0, result.readiness, 1e-9)
    }

    @Test
    fun readinessStaysWithinBoundsAcrossBoundaries() {
        val target = CurriculumCatalog.contentKeyCount
        val scenarios = listOf(
            emptyList(),
            listOf(AttemptRecord("k", "SS1", 0, 10)),                     // all wrong
            listOf(AttemptRecord("k", "SS1", 10, 10)),                    // all right
            (1..target).map { AttemptRecord(key(it), "SS1", it % 2, 2) }, // mixed
            (1..target + 5).map { AttemptRecord(key(it), "SS1", 1, 1) }   // overshoot
        )
        scenarios.forEach { scenario ->
            val result = ExamAnalytics.compute(scenario, target)
            assertTrue("readiness ${result.readiness}", result.readiness in 0.0..1.0)
            assertTrue("coverage ${result.coverage}", result.coverage in 0.0..1.0)
        }
    }

    @Test
    fun syllabusExposesThirtyOneReachableContentKeys() {
        // The fix derives the coverage denominator from the syllabus; this locks
        // the number so a curriculum change that alters it is caught here.
        assertEquals(31, CurriculumCatalog.contentKeyCount)
    }

    @Test
    fun historicalProgressRemainsCompatibleAfterTheFix() {
        // Historical attempts stored a bare content key; readiness consumes the
        // stored value unchanged — no migration, no rewriting.
        val result = ExamAnalytics.compute(
            listOf(AttemptRecord("intro", "SS1", correct = 3, total = 4)),
            CurriculumCatalog.contentKeyCount
        )
        assertEquals(1, result.attempts)
        assertEquals(0.75, result.accuracy, 1e-9)
        assertEquals(1.0 / CurriculumCatalog.contentKeyCount, result.coverage, 1e-9)
        assertTrue(result.readiness in 0.0..1.0)
    }
}
