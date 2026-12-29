package com.chemai.learn.domain.srs

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Deterministic scheduler maths — the heart of the offline spaced-repetition system. */
class SpacedRepetitionTest {

    private val today = 100L

    @Test
    fun brandNewCardIsDueImmediately() {
        val state = SpacedRepetition.initialState(today)
        assertEquals(0, state.repetitions)
        assertEquals(0, state.intervalDays)
        assertEquals(SpacedRepetition.DEFAULT_EASE_MILLI, state.easeMilli)
        assertEquals(today, state.dueEpochDay)
        assertTrue(SpacedRepetition.isDue(state, today))
    }

    @Test
    fun isDueRespectsDueDay() {
        val state = SpacedRepetition.initialState(today).copy(dueEpochDay = today + 3)
        assertFalse(SpacedRepetition.isDue(state, today))
        assertTrue(SpacedRepetition.isDue(state, today + 3))
        assertTrue(SpacedRepetition.isDue(state, today + 10))
    }

    @Test
    fun goodGradesGrowTheIntervalMonotonically() {
        var state = SpacedRepetition.initialState(today)
        state = SpacedRepetition.review(state, ReviewRating.GOOD, today)
        assertEquals(1, state.intervalDays)
        assertEquals(today + 1, state.dueEpochDay)

        state = SpacedRepetition.review(state, ReviewRating.GOOD, today + 1)
        assertEquals(2, state.repetitions)
        assertEquals(6, state.intervalDays)
        assertEquals(today + 7, state.dueEpochDay)

        state = SpacedRepetition.review(state, ReviewRating.GOOD, today + 7)
        assertEquals(3, state.repetitions)
        // 6 * 2.5 = 15 days
        assertEquals(15, state.intervalDays)
        assertEquals(today + 22, state.dueEpochDay)
    }

    @Test
    fun againResetsRepetitionsAndCountsALapse() {
        val learned = SpacedRepetition.initialState(today)
            .copy(repetitions = 5, intervalDays = 30, dueEpochDay = today + 30, lapses = 1)
        val reset = SpacedRepetition.review(learned, ReviewRating.AGAIN, today)
        assertEquals(0, reset.repetitions)
        assertEquals(0, reset.intervalDays)
        assertEquals(today, reset.dueEpochDay)
        assertEquals(2, reset.lapses)
        assertEquals(learned.easeMilli - 200, reset.easeMilli)
        assertTrue(SpacedRepetition.isDue(reset, today))
    }

    @Test
    fun hardIncreasesIntervalGentlyOnFirstReview() {
        val state = SpacedRepetition.review(SpacedRepetition.initialState(today), ReviewRating.HARD, today)
        assertEquals(1, state.repetitions)
        assertEquals(1, state.intervalDays)
        assertEquals(today + 1, state.dueEpochDay)
        assertEquals(SpacedRepetition.DEFAULT_EASE_MILLI - 150, state.easeMilli)
    }

    @Test
    fun easyStartsAtThreeDays() {
        val state = SpacedRepetition.review(SpacedRepetition.initialState(today), ReviewRating.EASY, today)
        assertEquals(3, state.intervalDays)
        assertEquals(today + 3, state.dueEpochDay)
        assertEquals(SpacedRepetition.DEFAULT_EASE_MILLI + 150, state.easeMilli)
    }

    @Test
    fun easeIsClampedAtBothEnds() {
        var low = SpacedRepetition.initialState(today)
        repeat(20) { low = SpacedRepetition.review(low, ReviewRating.AGAIN, today) }
        assertEquals(SpacedRepetition.MIN_EASE_MILLI, low.easeMilli)

        var high = SpacedRepetition.initialState(today)
        repeat(20) { high = SpacedRepetition.review(high, ReviewRating.EASY, today) }
        assertEquals(SpacedRepetition.MAX_EASE_MILLI, high.easeMilli)
    }

    @Test
    fun schedulingStateRoundTripsThroughPrimitives() {
        // The persisted Room row stores these primitives; ensure a reloaded state
        // schedules identically to one that never left memory.
        val inMemory = SpacedRepetition.review(SpacedRepetition.initialState(today), ReviewRating.GOOD, today)
        val reloaded = CardState(
            repetitions = inMemory.repetitions,
            intervalDays = inMemory.intervalDays,
            easeMilli = inMemory.easeMilli,
            dueEpochDay = inMemory.dueEpochDay,
            lapses = inMemory.lapses
        )
        assertEquals(inMemory, reloaded)
        assertEquals(
            SpacedRepetition.review(inMemory, ReviewRating.GOOD, today + 1),
            SpacedRepetition.review(reloaded, ReviewRating.GOOD, today + 1)
        )
    }
}
