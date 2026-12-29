package com.chemai.learn.ui.learning

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chemai.learn.chem.content.curriculum.ChemTopic
import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import com.chemai.learn.chem.content.curriculum.FlashcardFactory
import com.chemai.learn.data.local.LearningRepository
import com.chemai.learn.data.local.LessonProgressEntity
import com.chemai.learn.data.local.QuizAttemptEntity
import com.chemai.learn.data.local.ReviewLogEntity
import com.chemai.learn.domain.common.DayMath
import com.chemai.learn.domain.mastery.MasteryCalculator
import com.chemai.learn.domain.mastery.MasteryInput
import com.chemai.learn.domain.mastery.MasteryLevel
import com.chemai.learn.domain.progress.StreakCalculator
import com.chemai.learn.domain.srs.ReviewRating
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** Everything the personalised study dashboard and the curriculum list need. */
data class DashboardState(
    val dueCount: Int = 0,
    val streak: Int = 0,
    val longestStreak: Int = 0,
    val completedCount: Int = 0,
    val totalTopics: Int = 0,
    val overallProgress: Float = 0f,
    val continueTopic: ChemTopic? = null,
    val recommended: ChemTopic? = null,
    val weakTopics: List<ChemTopic> = emptyList(),
    val recentTopics: List<ChemTopic> = emptyList(),
    val masteryByKey: Map<String, MasteryLevel> = emptyMap(),
    val completedKeys: Set<String> = emptySet()
)

/**
 * Aggregates the offline learning store into dashboard figures and per-topic
 * mastery. Mastery is keyed by *content key* so a lesson, its quiz and its
 * flashcards all contribute to the same concept. Nothing here needs a network.
 */
class LearningViewModel(private val repository: LearningRepository) : ViewModel() {

    private val today: Long = DayMath.todayEpochDay()

    init {
        // Seed the spaced-repetition deck once (idempotent).
        viewModelScope.launch { repository.ensureDeck(FlashcardFactory.all(), today) }
    }

    val dashboard: StateFlow<DashboardState> = combine(
        repository.lessonProgress,
        repository.quizAttempts,
        repository.reviews,
        repository.activityDays,
        repository.observeDueCount(today)
    ) { progress, attempts, reviews, days, due ->
        buildState(progress, attempts, reviews, days, due)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        DashboardState(totalTopics = CurriculumCatalog.topicCount)
    )

    private fun buildState(
        progress: List<LessonProgressEntity>,
        attempts: List<QuizAttemptEntity>,
        reviews: List<ReviewLogEntity>,
        activityDays: List<Long>,
        due: Int
    ): DashboardState {
        val completedIds = progress.filter { it.completed }.map { it.topicId }.toSet()
        val completedKeys = completedIds.mapNotNull { keyOf(it) }.toSet()

        val attemptsByKey = attempts.groupBy { keyOf(it.topicId).orEmpty() }
        val reviewsByKey = reviews.groupBy { keyOf(it.topicId).orEmpty() }

        val allKeys = (completedKeys + attemptsByKey.keys + reviewsByKey.keys).filter { it.isNotEmpty() }
        val scores = HashMap<String, Double>()
        val levels = HashMap<String, MasteryLevel>()
        allKeys.forEach { key ->
            val att = attemptsByKey[key].orEmpty()
            val rev = reviewsByKey[key].orEmpty()
            val input = MasteryInput(
                lessonCompleted = key in completedKeys,
                quizCorrect = att.sumOf { it.correct },
                quizTotal = att.sumOf { it.total },
                cardsReviewed = rev.size,
                cardsCorrect = rev.count {
                    it.rating == ReviewRating.GOOD.name || it.rating == ReviewRating.EASY.name
                }
            )
            scores[key] = MasteryCalculator.score(input)
            levels[key] = MasteryCalculator.levelFor(input)
        }

        val topics = CurriculumCatalog.topics
        // A topic's prerequisites are topic identities, so completion is checked
        // against the completed topic ids rather than the content keys.
        val recommended = topics.firstOrNull { topic ->
            topic.id !in completedIds && topic.prerequisites.all { it in completedIds }
        }

        val mostRecent = progress.maxByOrNull { it.lastViewedAt }
        val continueTopic = mostRecent
            ?.let { CurriculumCatalog.topicById(it.topicId) }
            ?.takeIf { it.id !in completedIds }
            ?: recommended

        val recentTopics = progress
            .sortedByDescending { it.lastViewedAt }
            .mapNotNull { CurriculumCatalog.topicById(it.topicId) }
            .distinctBy { it.id }
            .take(5)

        val weakTopics = levels.entries
            .filter { it.value == MasteryLevel.LEARNING || it.value == MasteryLevel.FAMILIAR }
            .sortedBy { scores[it.key] ?: 0.0 }
            .mapNotNull { CurriculumCatalog.topicForKey(it.key) }
            .distinctBy { it.contentKey }
            .take(5)

        return DashboardState(
            dueCount = due,
            streak = StreakCalculator.currentStreak(activityDays, today),
            longestStreak = StreakCalculator.longestStreak(activityDays),
            completedCount = completedIds.size,
            totalTopics = topics.size,
            overallProgress = if (topics.isEmpty()) 0f else completedIds.size.toFloat() / topics.size,
            continueTopic = continueTopic,
            recommended = recommended,
            weakTopics = weakTopics,
            recentTopics = recentTopics,
            masteryByKey = levels,
            completedKeys = completedKeys
        )
    }

    /** Normalises any id (real topic id or "key:" seed id) to a content key. */
    private fun keyOf(rawTopicId: String): String? = CurriculumCatalog.contentKeyOf(rawTopicId)
}
