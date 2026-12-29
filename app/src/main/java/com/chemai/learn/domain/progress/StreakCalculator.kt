package com.chemai.learn.domain.progress

/**
 * Consecutive-day study streaks from a set of activity day indices. "Today
 * still counts" — a streak ending yesterday is also current, so a student does
 * not see their streak reset before studying.
 */
object StreakCalculator {

    fun currentStreak(activityEpochDays: Collection<Long>, today: Long): Int {
        if (activityEpochDays.isEmpty()) return 0
        val days = activityEpochDays.toHashSet()
        var cursor = if (days.contains(today)) today else today - 1
        if (!days.contains(cursor)) return 0
        var streak = 0
        while (days.contains(cursor)) {
            streak++
            cursor--
        }
        return streak
    }

    fun longestStreak(activityEpochDays: Collection<Long>): Int {
        if (activityEpochDays.isEmpty()) return 0
        val sorted = activityEpochDays.toSortedSet()
        var best = 1
        var run = 1
        var previous: Long? = null
        for (day in sorted) {
            if (previous != null) {
                run = if (day == previous + 1L) run + 1 else 1
            }
            if (run > best) best = run
            previous = day
        }
        return best
    }
}
