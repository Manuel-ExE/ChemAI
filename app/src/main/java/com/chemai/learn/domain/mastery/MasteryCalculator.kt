package com.chemai.learn.domain.mastery

/** Coarse mastery bands surfaced in the UI. */
enum class MasteryLevel(val label: String) {
    NOT_STARTED("Not started"),
    LEARNING("Learning"),
    FAMILIAR("Familiar"),
    PROFICIENT("Proficient"),
    MASTERED("Mastered")
}

/**
 * The evidence used to judge mastery of a single syllabus topic. Mastery is a
 * function of *demonstrated* performance — completing (opening) the lesson
 * alone can never exceed the LEARNING band.
 */
data class MasteryInput(
    val lessonCompleted: Boolean,
    val quizCorrect: Int = 0,
    val quizTotal: Int = 0,
    val cardsReviewed: Int = 0,
    val cardsCorrect: Int = 0
)

object MasteryCalculator {

    /** Weighted score in 0..1. Quiz accuracy and card accuracy dominate. */
    fun score(input: MasteryInput): Double {
        val quizAccuracy = if (input.quizTotal > 0) input.quizCorrect.toDouble() / input.quizTotal else 0.0
        val cardAccuracy = if (input.cardsReviewed > 0) input.cardsCorrect.toDouble() / input.cardsReviewed else 0.0

        // Confidence rises with how much evidence we have (avoids 1/1 = 100%).
        val quizConfidence = (input.quizTotal / 5.0).coerceIn(0.0, 1.0)
        val cardConfidence = (input.cardsReviewed / 8.0).coerceIn(0.0, 1.0)

        val completion = if (input.lessonCompleted) 1.0 else 0.0

        val evidence = 0.20 * completion +
            0.50 * quizAccuracy * quizConfidence +
            0.30 * cardAccuracy * cardConfidence

        return evidence.coerceIn(0.0, 1.0)
    }

    fun level(score: Double): MasteryLevel = when {
        score <= 0.0 -> MasteryLevel.NOT_STARTED
        score < 0.35 -> MasteryLevel.LEARNING
        score < 0.60 -> MasteryLevel.FAMILIAR
        score < 0.85 -> MasteryLevel.PROFICIENT
        else -> MasteryLevel.MASTERED
    }

    fun levelFor(input: MasteryInput): MasteryLevel = level(score(input))
}
