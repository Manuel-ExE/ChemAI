package com.chemai.learn.domain.srs

/** The four grades a student can give a flashcard, matching Anki-style reviews. */
enum class ReviewRating { AGAIN, HARD, GOOD, EASY }

/**
 * Persisted scheduling state for a single flashcard. All fields are plain
 * primitives so the state maps 1:1 to a Room row.
 *
 * @param easeMilli easiness factor stored as an integer (×1000), clamped to
 *   [MIN_EASE_MILLI]..[MAX_EASE_MILLI].
 * @param dueEpochDay UTC day index on which the card becomes due again.
 */
data class CardState(
    val repetitions: Int,
    val intervalDays: Int,
    val easeMilli: Int,
    val dueEpochDay: Long,
    val lapses: Int = 0
)

/**
 * A deterministic SM-2 style scheduler. Pure and side-effect free so it can be
 * exhaustively unit tested and run identically offline. "Again" resets the card
 * to the daily queue; the other grades grow the interval monotonically.
 */
object SpacedRepetition {

    const val MIN_EASE_MILLI = 1300
    const val MAX_EASE_MILLI = 2800
    const val DEFAULT_EASE_MILLI = 2500

    /** A brand-new card is due immediately. */
    fun initialState(today: Long): CardState =
        CardState(repetitions = 0, intervalDays = 0, easeMilli = DEFAULT_EASE_MILLI, dueEpochDay = today)

    fun isDue(state: CardState, today: Long): Boolean = state.dueEpochDay <= today

    /** Applies a review grade and returns the next scheduling state. */
    fun review(state: CardState, rating: ReviewRating, today: Long): CardState = when (rating) {
        ReviewRating.AGAIN -> {
            val ease = (state.easeMilli - 200).coerceAtLeast(MIN_EASE_MILLI)
            CardState(
                repetitions = 0,
                intervalDays = 0,
                easeMilli = ease,
                dueEpochDay = today,
                lapses = state.lapses + 1
            )
        }

        ReviewRating.HARD -> {
            val ease = (state.easeMilli - 150).coerceAtLeast(MIN_EASE_MILLI)
            val interval = if (state.repetitions == 0) 1 else maxOf(1, (state.intervalDays * 1.2).toInt())
            CardState(
                repetitions = state.repetitions + 1,
                intervalDays = interval,
                easeMilli = ease,
                dueEpochDay = today + interval,
                lapses = state.lapses
            )
        }

        ReviewRating.GOOD -> {
            val reps = state.repetitions + 1
            val interval = when (reps) {
                1 -> 1
                2 -> 6
                else -> maxOf(1, (state.intervalDays * state.easeMilli / 1000.0).toInt())
            }
            CardState(
                repetitions = reps,
                intervalDays = interval,
                easeMilli = state.easeMilli,
                dueEpochDay = today + interval,
                lapses = state.lapses
            )
        }

        ReviewRating.EASY -> {
            val ease = (state.easeMilli + 150).coerceAtMost(MAX_EASE_MILLI)
            val reps = state.repetitions + 1
            val interval = if (reps == 1) 3 else maxOf(3, (state.intervalDays * ease / 1000.0 * 1.3).toInt())
            CardState(
                repetitions = reps,
                intervalDays = interval,
                easeMilli = ease,
                dueEpochDay = today + interval,
                lapses = state.lapses
            )
        }
    }
}
