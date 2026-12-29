package com.chemai.learn.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LearningDao {

    // ---- Lesson progress -------------------------------------------------

    @Query("SELECT * FROM lesson_progress")
    fun observeAllProgress(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress WHERE topicId = :topicId LIMIT 1")
    suspend fun progressFor(topicId: String): LessonProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(entity: LessonProgressEntity)

    // ---- Flashcards (spaced repetition) ---------------------------------

    @Query("SELECT COUNT(*) FROM flashcard_state")
    fun observeCardCount(): Flow<Int>

    @Query("SELECT * FROM flashcard_state")
    fun observeAllCards(): Flow<List<FlashcardStateEntity>>

    @Query("SELECT * FROM flashcard_state WHERE cardId = :cardId LIMIT 1")
    suspend fun card(cardId: String): FlashcardStateEntity?

    @Query("SELECT * FROM flashcard_state WHERE dueEpochDay <= :today ORDER BY dueEpochDay ASC, cardId ASC")
    suspend fun dueCards(today: Long): List<FlashcardStateEntity>

    @Query("SELECT COUNT(*) FROM flashcard_state WHERE dueEpochDay <= :today")
    fun observeDueCount(today: Long): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCard(entity: FlashcardStateEntity)

    // ---- Review history -------------------------------------------------

    @Query("SELECT * FROM review_log ORDER BY reviewedAt DESC")
    fun observeReviews(): Flow<List<ReviewLogEntity>>

    @Query("SELECT DISTINCT epochDay FROM review_log")
    fun observeReviewDays(): Flow<List<Long>>

    @Insert
    suspend fun insertReview(entity: ReviewLogEntity)

    // ---- Quiz attempts --------------------------------------------------

    @Query("SELECT * FROM quiz_attempt")
    fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Query("SELECT DISTINCT epochDay FROM quiz_attempt")
    fun observeQuizDays(): Flow<List<Long>>

    @Insert
    suspend fun insertQuizAttempt(entity: QuizAttemptEntity)

    // ---- Bookmarks ------------------------------------------------------

    @Query("SELECT * FROM bookmark ORDER BY addedAt DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Query("SELECT * FROM bookmark WHERE questionId = :questionId LIMIT 1")
    suspend fun bookmark(questionId: String): BookmarkEntity?

    /**
     * Revision-aware bookmark lookup (Stage 6.2-D.3B): the bookmark stored for
     * the exact (questionId, questionRevision) pair, or null. The bookmark
     * primary key remains `questionId`, so at most one row exists per id.
     */
    @Query("SELECT * FROM bookmark WHERE questionId = :questionId AND questionRevision = :questionRevision LIMIT 1")
    suspend fun bookmark(questionId: String, questionRevision: Int): BookmarkEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBookmark(entity: BookmarkEntity)

    @Query("DELETE FROM bookmark WHERE questionId = :questionId")
    suspend fun deleteBookmark(questionId: String)

    // ---- Wrong answers --------------------------------------------------

    @Query("SELECT * FROM wrong_answer ORDER BY createdAt DESC")
    fun observeWrongAnswers(): Flow<List<WrongAnswerEntity>>

    @Insert
    suspend fun insertWrongAnswer(entity: WrongAnswerEntity)

    @Query("DELETE FROM wrong_answer WHERE id = :id")
    suspend fun deleteWrongAnswer(id: Long)

    @Query("DELETE FROM wrong_answer")
    suspend fun clearWrongAnswers()

    // ---- Examination attempts -------------------------------------------

    @Query("SELECT * FROM exam_attempt ORDER BY takenAt DESC")
    fun observeExamAttempts(): Flow<List<ExamAttemptEntity>>

    @Insert
    suspend fun insertExamAttempt(entity: ExamAttemptEntity)
}
