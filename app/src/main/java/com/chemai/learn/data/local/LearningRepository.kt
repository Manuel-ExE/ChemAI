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
    val bookmarks: Flow<List<BookmarkEntity>> = dao.observeBookmarks()
    val wrongAnswers: Flow<List<WrongAnswerEntity>> = dao.observeWrongAnswers()
    val examAttempts: Flow<List<ExamAttemptEntity>> = dao.observeExamAttempts()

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

    // ---- Bookmarks ------------------------------------------------------

    suspend fun isBookmarked(questionId: String): Boolean = dao.bookmark(questionId) != null

    /** True when a bookmark exists for the exact (id, revision) pair. */
    suspend fun isBookmarked(questionId: String, questionRevision: Int): Boolean =
        dao.bookmark(questionId, questionRevision) != null

    /**
     * Adds the bookmark if absent, removes it if present. Returns the new
     * state. The stored row records the actual [questionRevision] of the
     * question presented to the student (Stage 6.2-D.3B); the legacy
     * id+topic overload defaults to revision 1, the only revision that
     * exists today. The bookmark primary key stays `questionId`, so toggling
     * is per question regardless of revision.
     */
    suspend fun toggleBookmark(
        questionId: String,
        topicId: String,
        questionRevision: Int = 1
    ): Boolean {
        return if (dao.bookmark(questionId) == null) {
            dao.upsertBookmark(
                BookmarkEntity(
                    questionId = questionId,
                    topicId = topicId,
                    addedAt = System.currentTimeMillis(),
                    questionRevision = questionRevision
                )
            )
            true
        } else {
            dao.deleteBookmark(questionId)
            false
        }
    }

    suspend fun removeBookmark(questionId: String) = dao.deleteBookmark(questionId)

    // ---- Wrong answers --------------------------------------------------

    /**
     * Records a wrong answer against the actual [questionRevision] of the
     * question presented, so the stored chosen index later resolves against
     * that revision's original ordered options. The legacy overload defaults
     * to revision 1 (see [toggleBookmark]).
     */
    suspend fun recordWrongAnswer(
        questionId: String,
        topicId: String,
        chosenIndex: Int,
        today: Long,
        questionRevision: Int = 1
    ) {
        dao.insertWrongAnswer(
            WrongAnswerEntity(
                questionId = questionId,
                topicId = topicId,
                chosenIndex = chosenIndex,
                createdAt = System.currentTimeMillis(),
                epochDay = today,
                questionRevision = questionRevision
            )
        )
    }

    suspend fun removeWrongAnswer(id: Long) = dao.deleteWrongAnswer(id)

    suspend fun clearWrongAnswers() = dao.clearWrongAnswers()

    // ---- Examination attempts -------------------------------------------

    suspend fun recordExamAttempt(
        board: String,
        correct: Int,
        total: Int,
        durationSeconds: Int,
        today: Long
    ) {
        dao.insertExamAttempt(
            ExamAttemptEntity(
                board = board,
                correct = correct,
                total = total,
                durationSeconds = durationSeconds,
                takenAt = System.currentTimeMillis(),
                epochDay = today
            )
        )
    }
}
