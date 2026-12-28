package com.chemai.learn.domain.common

/**
 * Small date helper used by spaced repetition and streaks. We deliberately use a
 * plain UTC day index (no java.time) so the logic works on Android 8.1 without
 * needing core-library desugaring, and stays trivially unit-testable.
 */
object DayMath {

    const val MILLIS_PER_DAY = 86_400_000L

    fun epochDay(millis: Long): Long = Math.floorDiv(millis, MILLIS_PER_DAY)

    fun todayEpochDay(): Long = epochDay(System.currentTimeMillis())
}
