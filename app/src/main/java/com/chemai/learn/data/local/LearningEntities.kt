package com.chemai.learn.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Stage 6.2-D.3B: question-linked records store the explicit content
 * revision of the question that was presented, alongside its permanent id.
 * Legacy rows migrated from schema v3 carry revision 1 (the frozen D.3A
 * content). Resolution must use the exact stored revision
 * (`ExamQuestionBank.byIdAndRevision`); the latest revision is never silently
 * substituted for a missing historical one.
 */

/** Per-topic lesson completion state. */
@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val topicId: String,
    val completed: Boolean,
    val lastViewedAt: Long
)

/**
 * Persisted spaced-repetition state for a flashcard. One row per card; the
 * scheduling fields mirror [com.chemai.learn.domain.srs.CardState].
 */
@Entity(tableName = "flashcard_state")
data class FlashcardStateEntity(
    @PrimaryKey val cardId: String,
    val topicId: String,
    val front: String,
    val back: String,
    val repetitions: Int,
    val intervalDays: Int,
    val easeMilli: Int,
    val dueEpochDay: Long,
    val lapses: Int
)

/** Immutable review history entry (used for streaks and analytics). */
@Entity(tableName = "review_log")
data class ReviewLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val cardId: String,
    val topicId: String,
    val rating: String,
    val reviewedAt: Long,
    val epochDay: Long,
    val previousIntervalDays: Int,
    val newIntervalDays: Int
)

/** A completed quiz attempt for a topic. */
@Entity(tableName = "quiz_attempt")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val topicId: String,
    val correct: Int,
    val total: Int,
    val answeredAt: Long,
    val epochDay: Long
)

/** A bookmarked examination/practice question (for later revision). */
@Entity(tableName = "bookmark")
data class BookmarkEntity(
    @PrimaryKey val questionId: String,
    val topicId: String,
    val addedAt: Long,
    val questionRevision: Int = 1
)

/** A recorded wrong answer, kept for focused revision until cleared. */
@Entity(tableName = "wrong_answer")
data class WrongAnswerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val questionId: String,
    val topicId: String,
    val chosenIndex: Int,
    val createdAt: Long,
    val epochDay: Long,
    val questionRevision: Int = 1
)

/** A completed examination-simulator attempt. */
@Entity(tableName = "exam_attempt")
data class ExamAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val board: String,
    val correct: Int,
    val total: Int,
    val durationSeconds: Int,
    val takenAt: Long,
    val epochDay: Long
)
