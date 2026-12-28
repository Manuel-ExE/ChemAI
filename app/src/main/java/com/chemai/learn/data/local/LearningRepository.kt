package com.chemai.learn.data.local

import com.chemai.learn.chem.content.curriculum.FlashcardSeed
import com.chemai.learn.domain.srs.CardState
import com.chemai.learn.domain.srs.ReviewRating
import com.chemai.learn.domain.srs.SpacedRepetition
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

/**
 * Offline learning store: lesson progress, spaced-repetition card state, review
 * history and quiz attempts. Everything is Room-backed and works with no
 * network connection. Scheduling logic itself lives in the pure
 * [SpacedRepetition] domain object so it can be unit tested.
 */
class LearningRepository(private val dao: LearningDao) {

    val lessonProgress: Flow<List<LessonProgressEntity>> = dao.observeAllProgress()
    val cards: Flow<List<FlashcardStateEntity>> = dao.observeAllCards()
    val cardCount: Flow<Int> = dao.observeCardCount()
    val reviews: Flow<List<ReviewLogEntity>> = dao.observeReviews()
    val quizAttempts: Flow<List<QuizAttemptEntity>> = dao.observeQuizAttempts()

    /** Distinct study days (from reviews and quizzes) for streak calculation. */
    val activityDays: Flow<List<Long>> =
        combine(dao.observeReviewDays(), dao.observeQuizDays()) { reviews, quizzes ->
            (reviews + quizzes).distinct()
        }

    fun observeDueCount(today: Long): Flow<Int> = dao.observeDueCount(today)

    suspend fun dueCards(today: Long): List<FlashcardStateEntity> = dao.dueCards(today)

    suspend fun markLessonCompleted(topicId: String) {
        dao.upsertProgress(
            LessonProgressEntity(
                topicId = topicId,
                completed = true,
                lastViewedAt = System.currentTimeMillis()
            )
        )
    }

    /** Seeds the deck once; existing cards are left untouched (idempotent). */
    suspend fun ensureDeck(seeds: List<FlashcardSeed>, today: Long) {
        seeds.forEach { seed ->
            if (dao.card(seed.cardId) == null) {
                val state = SpacedRepetition.initialState(today)
                dao.upsertCard(
                    FlashcardStateEntity(
                        cardId = seed.cardId,
                        topicId = seed.topicId,
                        front = seed.front,
                        back = seed.back,
                        repetitions = state.repetitions,
                        intervalDays = state.intervalDays,
                        easeMilli = state.easeMilli,
                        dueEpochDay = state.dueEpochDay,
                        lapses = state.lapses
                    )
                )
            }
        }
    }

    /** Grades one card, updates its schedule and appends a review-log row. */
    suspend fun grade(card: FlashcardStateEntity, rating: ReviewRating, today: Long) {
        val previous = CardState(
            repetitions = card.repetitions,
            intervalDays = card.intervalDays,
            easeMilli = card.easeMilli,
            dueEpochDay = card.dueEpochDay,
            lapses = card.lapses
        )
        val next = SpacedRepetition.review(previous, rating, today)
        dao.upsertCard(
            card.copy(
                repetitions = next.repetitions,
                intervalDays = next.intervalDays,
                easeMilli = next.easeMilli,
                dueEpochDay = next.dueEpochDay,
                lapses = next.lapses
            )
        )
        dao.insertReview(
            ReviewLogEntity(
                cardId = card.cardId,
                topicId = card.topicId,
                rating = rating.name,
                reviewedAt = System.currentTimeMillis(),
                epochDay = today,
                previousIntervalDays = previous.intervalDays,
                newIntervalDays = next.intervalDays
            )
        )
    }

    suspend fun recordQuiz(topicId: String, correct: Int, total: Int, today: Long) {
        dao.insertQuizAttempt(
            QuizAttemptEntity(
                topicId = topicId,
                correct = correct,
                total = total,
                answeredAt = System.currentTimeMillis(),
                epochDay = today
            )
        )
    }
}
