package com.chemai.learn.domain.quiz

/** Outcome of answering a set of questions, index-aligned with the questions. */
data class QuizOutcome(val results: List<Boolean>) {
    val correct: Int get() = results.count { it }
    val total: Int get() = results.size
    val accuracy: Double get() = if (total == 0) 0.0 else correct.toDouble() / total
    val isPerfect: Boolean get() = total > 0 && correct == total

    /** Indices of the questions that were answered incorrectly (for retry). */
    fun incorrectIndices(): List<Int> = results.indices.filter { !results[it] }
}

/**
 * Pure scoring for the topic quizzes. The UI builds the selection list with the
 * same length as the question list, using `null` for unanswered questions, so
 * scoring is a straight index comparison and stays perfectly unit-testable.
 */
object QuizScorer {

    fun score(selected: List<Int?>, correctIndices: List<Int>): QuizOutcome {
        require(selected.size == correctIndices.size) {
            "selected and correct lists must be the same length"
        }
        return QuizOutcome(selected.indices.map { selected[it] == correctIndices[it] })
    }
}
