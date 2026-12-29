package com.chemai.learn.ui.screens.exam

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import com.chemai.learn.data.local.ExamAttemptEntity
import com.chemai.learn.data.local.LearningRepository
import com.chemai.learn.domain.exam.AttemptRecord
import com.chemai.learn.domain.exam.ExamAnalytics
import com.chemai.learn.domain.exam.LevelAccuracy
import com.chemai.learn.domain.exam.TopicAccuracy
import com.chemai.learn.domain.mastery.MasteryLevel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

/** Everything the examination preparation dashboard renders. */
data class ExamPrepState(
    val readiness: Double = 0.0,
    val readinessLabel: String = MasteryLevel.NOT_STARTED.label,
    val accuracy: Double = 0.0,
    val questionsAnswered: Int = 0,
    val attempts: Int = 0,
    val coverage: Double = 0.0,
    val byLevel: List<LevelAccuracy> = emptyList(),
    val weakest: List<TopicAccuracy> = emptyList(),
    val bookmarkCount: Int = 0,
    val wrongCount: Int = 0,
    val recentExams: List<ExamAttemptEntity> = emptyList()
)

/**
 * Builds the examination preparation dashboard and the analytics from the
 * offline store. Every recorded quiz/exam attempt is re-expressed as a pure
 * [AttemptRecord] (keyed by content key) and fed to [ExamAnalytics], so the
 * figures are deterministic and testable.
 */
class ExamPrepViewModel(repository: LearningRepository) : ViewModel() {

    val state: StateFlow<ExamPrepState> = combine(
        repository.quizAttempts,
        repository.bookmarks,
        repository.wrongAnswers,
        repository.examAttempts
    ) { attempts, bookmarks, wrong, exams ->
        val records = attempts.map { attempt ->
            AttemptRecord(
                contentKey = attempt.topicId,
                level = CurriculumCatalog.topicForKey(attempt.topicId).level,
                correct = attempt.correct,
                total = attempt.total
            )
        }
        val analytics = ExamAnalytics.compute(records, CurriculumCatalog.contentKeyCount) { key ->
            CurriculumCatalog.topicForKey(key).title
        }
        ExamPrepState(
            readiness = analytics.readiness,
            readinessLabel = analytics.readinessLevel.label,
            accuracy = analytics.accuracy,
            questionsAnswered = analytics.questionsAnswered,
            attempts = analytics.attempts,
            coverage = analytics.coverage,
            byLevel = analytics.byLevel,
            weakest = analytics.weakest,
            bookmarkCount = bookmarks.size,
            wrongCount = wrong.size,
            recentExams = exams.take(5)
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        ExamPrepState()
    )
}
