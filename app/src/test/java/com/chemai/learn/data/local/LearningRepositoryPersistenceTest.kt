package com.chemai.learn.data.local

import com.chemai.learn.chem.content.curriculum.FlashcardSeed
import com.chemai.learn.domain.srs.ReviewRating
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * In-memory [LearningDao] used to exercise the offline [LearningRepository]
 * against the real persistence contract without needing a device or Room:
 * it stores exactly what Room would, so scheduling/progress survives a reload.
 * Shared with other tests in this package (Stage 6.2-D.3C revision tests).
 */
class FakeLearningDao : LearningDao {
    private val progress = MutableStateFlow<Map<String, LessonProgressEntity>>(emptyMap())
    private val cards = MutableStateFlow<Map<String, FlashcardStateEntity>>(emptyMap())
    private val reviews = MutableStateFlow<List<ReviewLogEntity>>(emptyList())
    private val quizzes = MutableStateFlow<List<QuizAttemptEntity>>(emptyList())
    private val bookmarks = MutableStateFlow<Map<String, BookmarkEntity>>(emptyMap())
    private val wrongAnswers = MutableStateFlow<List<WrongAnswerEntity>>(emptyList())
    private val examAttempts = MutableStateFlow<List<ExamAttemptEntity>>(emptyList())

    override fun observeAllProgress(): Flow<List<LessonProgressEntity>> = progress.map { it.values.toList() }
    override suspend fun progressFor(topicId: String): LessonProgressEntity? = progress.value[topicId]
    override suspend fun upsertProgress(entity: LessonProgressEntity) {
        progress.value = progress.value + (entity.topicId to entity)
    }

    override fun observeCardCount(): Flow<Int> = cards.map { it.size }
    override fun observeAllCards(): Flow<List<FlashcardStateEntity>> = cards.map { it.values.toList() }
    override suspend fun card(cardId: String): FlashcardStateEntity? = cards.value[cardId]
    override suspend fun dueCards(today: Long): List<FlashcardStateEntity> =
        cards.value.values.filter { it.dueEpochDay <= today }
            .sortedWith(compareBy({ it.dueEpochDay }, { it.cardId }))
    override fun observeDueCount(today: Long): Flow<Int> =
        cards.map { m -> m.values.count { it.dueEpochDay <= today } }
    override suspend fun upsertCard(entity: FlashcardStateEntity) {
        cards.value = cards.value + (entity.cardId to entity)
    }

    override fun observeReviews(): Flow<List<ReviewLogEntity>> =
        reviews.map { list -> list.sortedByDescending { it.reviewedAt } }
    override fun observeReviewDays(): Flow<List<Long>> =
        reviews.map { list -> list.map { it.epochDay }.distinct() }
    override suspend fun insertReview(entity: ReviewLogEntity) {
        reviews.value = reviews.value + entity
    }

    override fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>> = quizzes.map { it.toList() }
    override fun observeQuizDays(): Flow<List<Long>> =
        quizzes.map { list -> list.map { it.epochDay }.distinct() }
    override suspend fun insertQuizAttempt(entity: QuizAttemptEntity) {
        quizzes.value = quizzes.value + entity
    }

    override fun observeBookmarks(): Flow<List<BookmarkEntity>> =
        bookmarks.map { m -> m.values.sortedByDescending { it.addedAt } }
    override suspend fun bookmark(questionId: String): BookmarkEntity? = bookmarks.value[questionId]
    override suspend fun bookmark(questionId: String, questionRevision: Int): BookmarkEntity? =
        bookmarks.value[questionId]?.takeIf { it.questionRevision == questionRevision }
    override suspend fun upsertBookmark(entity: BookmarkEntity) {
        bookmarks.value = bookmarks.value + (entity.questionId to entity)
    }
    override suspend fun deleteBookmark(questionId: String) {
        bookmarks.value = bookmarks.value - questionId
    }

    override fun observeWrongAnswers(): Flow<List<WrongAnswerEntity>> =
        wrongAnswers.map { list -> list.sortedByDescending { it.createdAt } }
    override suspend fun insertWrongAnswer(entity: WrongAnswerEntity) {
        val stored = entity.copy(id = (wrongAnswers.value.maxOfOrNull { it.id } ?: 0L) + 1)
        wrongAnswers.value = wrongAnswers.value + stored
    }
    override suspend fun deleteWrongAnswer(id: Long) {
        wrongAnswers.value = wrongAnswers.value.filterNot { it.id == id }
    }
    override suspend fun clearWrongAnswers() {
        wrongAnswers.value = emptyList()
    }

    override fun observeExamAttempts(): Flow<List<ExamAttemptEntity>> =
        examAttempts.map { list -> list.sortedByDescending { it.takenAt } }
    override suspend fun insertExamAttempt(entity: ExamAttemptEntity) {
        examAttempts.value = examAttempts.value + entity
    }
}

class LearningRepositoryPersistenceTest {

    private val today = 500L
    private val seed = FlashcardSeed("key:atom:D0", "key:atom", "Define: Atom", "The smallest particle…")

    @Test
    fun ensureDeckSeedsOnceAndIsIdempotent() = runBlocking {
        val dao = FakeLearningDao()
        val repo = LearningRepository(dao)

        repo.ensureDeck(listOf(seed), today)
        assertEquals(1, repo.cardCount.first())
        val firstDue = dao.card(seed.cardId)!!.dueEpochDay
        assertEquals(today, firstDue)

        // Simulate grading, then a later app restart (ensureDeck runs again).
        repo.grade(dao.card(seed.cardId)!!, ReviewRating.GOOD, today)
        val afterGrade = dao.card(seed.cardId)!!

        repo.ensureDeck(listOf(seed), today + 30)
        assertEquals("reseed must not overwrite existing scheduling", afterGrade, dao.card(seed.cardId))
    }

    @Test
    fun gradePersistsNewStateAndAppendsReviewHistory() = runBlocking {
        val dao = FakeLearningDao()
        val repo = LearningRepository(dao)
        repo.ensureDeck(listOf(seed), today)

        val before = dao.card(seed.cardId)!!
        repo.grade(before, ReviewRating.GOOD, today)

        val after = dao.card(seed.cardId)!!
        assertEquals(before.repetitions + 1, after.repetitions)
        assertEquals(1, after.intervalDays)
        assertEquals(today + 1, after.dueEpochDay)

        val history = dao.observeReviews().first()
        assertEquals(1, history.size)
        assertEquals(seed.cardId, history.first().cardId)
        assertEquals(ReviewRating.GOOD.name, history.first().rating)
        assertEquals(today, history.first().epochDay)
    }

    @Test
    fun gradedCardLeavesTheDueQueue() = runBlocking {
        val dao = FakeLearningDao()
        val repo = LearningRepository(dao)
        repo.ensureDeck(listOf(seed), today)

        assertEquals(1, repo.dueCards(today).size)
        assertEquals(1, repo.observeDueCount(today).first())

        repo.grade(dao.card(seed.cardId)!!, ReviewRating.GOOD, today)

        assertTrue(repo.dueCards(today).isEmpty())
        assertEquals(0, repo.observeDueCount(today).first())
        assertEquals(1, repo.dueCards(today + 1).size)
    }

    @Test
    fun lessonCompletionPersists() = runBlocking {
        val dao = FakeLearningDao()
        val repo = LearningRepository(dao)

        assertNull(dao.progressFor("gas-laws|ss2|first-term"))
        repo.markLessonCompleted("gas-laws|ss2|first-term")

        val stored = dao.progressFor("gas-laws|ss2|first-term")
        assertNotNull(stored)
        assertTrue(stored!!.completed)
        assertEquals("gas-laws|ss2|first-term", repo.lessonProgress.first().single().topicId)
    }

    @Test
    fun quizAttemptsPersist() = runBlocking {
        val dao = FakeLearningDao()
        val repo = LearningRepository(dao)

        repo.recordQuiz("key:atom", correct = 3, total = 4, today = today)

        val attempts = repo.quizAttempts.first()
        assertEquals(1, attempts.size)
        assertEquals("key:atom", attempts.first().topicId)
        assertEquals(3, attempts.first().correct)
        assertEquals(4, attempts.first().total)
    }

    @Test
    fun activityDaysCombineReviewsAndQuizzes() = runBlocking {
        val dao = FakeLearningDao()
        val repo = LearningRepository(dao)
        repo.ensureDeck(listOf(seed), today)

        repo.recordQuiz("key:atom", 2, 2, today)
        repo.grade(dao.card(seed.cardId)!!, ReviewRating.GOOD, today + 1)

        val days = repo.activityDays.first()
        assertEquals(setOf(today, today + 1), days.toSet())
    }

    @Test
    fun bookmarkTogglePersistsAndRemoves() = runBlocking {
        val dao = FakeLearningDao()
        val repo = LearningRepository(dao)

        assertFalse(repo.isBookmarked("q1"))
        assertTrue(repo.toggleBookmark("q1", "key:atom"))
        assertTrue(repo.isBookmarked("q1"))
        assertEquals(1, repo.bookmarks.first().size)
        assertEquals("q1", repo.bookmarks.first().single().questionId)

        assertFalse(repo.toggleBookmark("q1", "key:atom"))
        assertFalse(repo.isBookmarked("q1"))
        assertTrue(repo.bookmarks.first().isEmpty())
    }

    @Test
    fun wrongAnswersPersistAndCanBeRemovedOrCleared() = runBlocking {
        val dao = FakeLearningDao()
        val repo = LearningRepository(dao)

        repo.recordWrongAnswer("q1", "key:atom", chosenIndex = 2, today = today)
        repo.recordWrongAnswer("q2", "key:gas", chosenIndex = -1, today = today)

        val stored = repo.wrongAnswers.first()
        assertEquals(2, stored.size)
        assertEquals(setOf("q1", "q2"), stored.map { it.questionId }.toSet())

        repo.removeWrongAnswer(stored.first().id)
        assertEquals(1, repo.wrongAnswers.first().size)

        repo.clearWrongAnswers()
        assertTrue(repo.wrongAnswers.first().isEmpty())
    }

    @Test
    fun examAttemptPersists() = runBlocking {
        val dao = FakeLearningDao()
        val repo = LearningRepository(dao)

        repo.recordExamAttempt("JAMB", correct = 30, total = 40, durationSeconds = 1200, today = today)

        val attempts = repo.examAttempts.first()
        assertEquals(1, attempts.size)
        assertEquals("JAMB", attempts.first().board)
        assertEquals(30, attempts.first().correct)
        assertEquals(40, attempts.first().total)
    }

    // ---- Stage 6.2-D.3B: revision-aware persistence -----------------------

    @Test
    fun newRecordsStoreTheActualPresentedRevision() = runBlocking {
        val dao = FakeLearningDao()
        val repo = LearningRepository(dao)

        // Synthetic revision only — no production content is modified; this
        // proves the repository persists the revision it was given verbatim.
        repo.toggleBookmark("q-rev", "key:atom", questionRevision = 7)
        repo.recordWrongAnswer("q-rev", "key:atom", chosenIndex = 2, today = today, questionRevision = 7)

        val bookmark = repo.bookmarks.first().single()
        assertEquals(7, bookmark.questionRevision)
        assertTrue(repo.isBookmarked("q-rev", 7))
        assertFalse(repo.isBookmarked("q-rev", 1))

        val wrong = repo.wrongAnswers.first().single()
        assertEquals(7, wrong.questionRevision)
        assertEquals(2, wrong.chosenIndex)
    }

    @Test
    fun legacyOverloadsDefaultToRevision1() = runBlocking {
        val dao = FakeLearningDao()
        val repo = LearningRepository(dao)

        repo.toggleBookmark("q-legacy", "key:atom")
        repo.recordWrongAnswer("q-legacy", "key:atom", chosenIndex = 0, today = today)

        assertEquals(1, repo.bookmarks.first().single().questionRevision)
        assertEquals(1, repo.wrongAnswers.first().single().questionRevision)
        assertTrue(repo.isBookmarked("q-legacy", 1))
    }
}
