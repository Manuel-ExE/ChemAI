package com.chemai.learn.domain.progress

import org.junit.Assert.assertEquals
import org.junit.Test

class StreakCalculatorTest {

    private val today = 1_000L

    @Test
    fun noActivityMeansNoStreak() {
        assertEquals(0, StreakCalculator.currentStreak(emptyList(), today))
        assertEquals(0, StreakCalculator.longestStreak(emptyList()))
    }

    @Test
    fun studyingTodayKeepsTheStreak() {
        val days = listOf(today, today - 1, today - 2)
        assertEquals(3, StreakCalculator.currentStreak(days, today))
    }

    @Test
    fun aStreakEndingYesterdayIsStillCurrent() {
        // The student has not studied *yet today* but should not lose the run.
        val days = listOf(today - 1, today - 2, today - 3)
        assertEquals(3, StreakCalculator.currentStreak(days, today))
    }

    @Test
    fun aGapBreaksTheCurrentStreak() {
        val days = listOf(today - 2, today - 3, today - 4)
        assertEquals(0, StreakCalculator.currentStreak(days, today))
    }

    @Test
    fun longestStreakFindsAnEarlierRun() {
        val days = listOf(
            today - 20, today - 19, today - 18, today - 17, // run of 4
            today, today - 1                                 // run of 2
        )
        assertEquals(4, StreakCalculator.longestStreak(days))
        assertEquals(2, StreakCalculator.currentStreak(days, today))
    }

    @Test
    fun duplicateDaysDoNotInflateStreaks() {
        val days = listOf(today, today, today - 1, today - 1)
        assertEquals(2, StreakCalculator.currentStreak(days, today))
        assertEquals(2, StreakCalculator.longestStreak(days))
    }
}
