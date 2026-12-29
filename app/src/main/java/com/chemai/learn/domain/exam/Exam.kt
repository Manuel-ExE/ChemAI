package com.chemai.learn.domain.exam

import com.chemai.learn.domain.mastery.MasteryCalculator
import com.chemai.learn.domain.mastery.MasteryLevel

/**
 * The public examination boards the app prepares senior-secondary students for.
 * [levels] limits the syllabus scope a board draws its objective questions from,
 * [objectiveCount] is how many questions a full paper contains and
 * [durationMinutes] is the allowance shown by the timed simulator.
 */
enum class ExamBoard(
    val label: String,
    val objectiveCount: Int,
    val durationMinutes: Int,
    val levels: List<String>
) {
    JAMB("JAMB", 40, 45, listOf("SS3")),
    WAEC("WAEC", 50, 60, listOf("SS1", "SS2", "SS3")),
    NECO("NECO", 50, 60, listOf("SS1", "SS2", "SS3"));

    val durationSeconds: Int get() = durationMinutes * 60

    companion object {
        fun fromKey(key: String): ExamBoard = entries.firstOrNull { it.name == key } ?: WAEC
    }
}

/** One topic's recorded performance, used to build examination analytics. */
data class AttemptRecord(
    val contentKey: String,
    val level: String,
    val correct: Int,
    val total: Int
)

/** Aggregate accuracy for a whole class level (SS1/SS2/SS3). */
data class LevelAccuracy(val level: String, val correct: Int, val total: Int) {
    val accuracy: Double get() = if (total == 0) 0.0 else correct.toDouble() / total
}

/** Per-topic accuracy, surfaced as "areas to strengthen". */
data class TopicAccuracy(val key: String, val label: String, val correct: Int, val total: Int) {
    val accuracy: Double get() = if (total == 0) 0.0 else correct.toDouble() / total
}

/** The full analytics summary rendered by the examination preparation dashboard. */
data class ExamAnalyticsResult(
    val attempts: Int,
    val questionsAnswered: Int,
    val correct: Int,
    val accuracy: Double,
    val coverageKeys: Int,
    val coverage: Double,
    val readiness: Double,
    val readinessLevel: MasteryLevel,
    val byLevel: List<LevelAccuracy>,
    val weakest: List<TopicAccuracy>
)

/**
 * Pure examination analytics. Combines every recorded attempt into an overall
 * accuracy, a per-level breakdown, the weakest topics and an overall "readiness"
 * score that blends how accurate the student is with how much of the syllabus
 * they have actually attempted. No network or Android dependency, so it is
 * fully unit-testable.
 */
object ExamAnalytics {

    /** How much of readiness comes from how accurate the student is. */
    private const val ACCURACY_WEIGHT = 0.7

    /** How much of readiness comes from how much of the syllabus is covered. */
    private const val COVERAGE_WEIGHT = 0.3

    /**
     * Computes the analytics summary.
     *
     * @param coverageTarget the number of distinct content keys that can be
     *   attempted across the syllabus — the denominator for coverage. It must be
     *   the real reachable-key count (see `CurriculumCatalog.contentKeyCount`),
     *   **not** a fixed constant. Because several topics legitimately share one
     *   conceptual key, a hard-coded target over-states the maximum achievable
     *   coverage and structurally caps readiness below 100% even for a perfect
     *   student. A non-positive target is treated as "no measurable coverage".
     */
    fun compute(
        records: List<AttemptRecord>,
        coverageTarget: Int,
        labelFor: (String) -> String = { it }
    ): ExamAnalyticsResult {
        val questions = records.sumOf { it.total }
        val correct = records.sumOf { it.correct }
        val accuracy = if (questions == 0) 0.0 else correct.toDouble() / questions

        val byKey = records.groupBy { it.contentKey }
        val perTopic = byKey.map { (key, list) ->
            TopicAccuracy(
                key = key,
                label = labelFor(key),
                correct = list.sumOf { it.correct },
                total = list.sumOf { it.total }
            )
        }

        val coverage = if (coverageTarget <= 0) 0.0
        else (byKey.size.toDouble() / coverageTarget).coerceIn(0.0, 1.0)

        val byLevel = records.groupBy { it.level }
            .map { (level, list) -> LevelAccuracy(level, list.sumOf { it.correct }, list.sumOf { it.total }) }
            .sortedBy { it.level }

        val weakest = perTopic
            .filter { it.total > 0 }
            .sortedWith(compareBy({ it.accuracy }, { it.key }))
            .take(5)

        val readiness = (ACCURACY_WEIGHT * accuracy + COVERAGE_WEIGHT * coverage).coerceIn(0.0, 1.0)

        return ExamAnalyticsResult(
            attempts = records.size,
            questionsAnswered = questions,
            correct = correct,
            accuracy = accuracy,
            coverageKeys = byKey.size,
            coverage = coverage,
            readiness = readiness,
            readinessLevel = MasteryCalculator.level(readiness),
            byLevel = byLevel,
            weakest = weakest
        )
    }
}
