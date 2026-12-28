package com.chemai.learn.data.local

import com.chemai.learn.chem.content.curriculum.FlashcardSeed
import com.chemai.learn.domain.srs.ReviewRating
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * In-memory [LearningDao] used to exercise the offline [LearningRepository]
 * against the real persistence contract without needing a device or Room:
 * it stores exactly what Room would, so scheduling/progress survives a reload.
 */
private class FakeLearningDao : LearningDao {
    private val progress = MutableStateFlow<Map<String, LessonProgressEntity>>(emptyMap())
    private val cards = MutableStateFlow<Map<String, FlashcardStateEntity>>(emptyMap())
    private val reviews = MutableStateFlow<List<ReviewLogEntity>>(emptyList())
    private val quizzes = MutableStateFlow<List<QuizAttemptEntity>>(emptyList())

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
}
