package com.chemai.learn.ui.screens.practice

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chemai.learn.chem.content.curriculum.ChemTopic
import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import com.chemai.learn.data.local.LearningRepository
import com.chemai.learn.domain.exam.AttemptRecord
import com.chemai.learn.domain.exam.ExamAnalytics
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

/** The topic-based / targeted practice hub's data. */
data class PracticeHubState(
    val weakTopics: List<ChemTopic> = emptyList(),
    val bookmarkCount: Int = 0,
    val wrongCount: Int = 0
)

/**
 * Supplies the practice hub: the topics the student is weakest at (so they can
 * be practised directly) plus the size of the bookmark and wrong-answer lists.
 */
class PracticeHubViewModel(repository: LearningRepository) : ViewModel() {

    val state: StateFlow<PracticeHubState> = combine(
        repository.quizAttempts,
        repository.bookmarks,
        repository.wrongAnswers
    ) { attempts, bookmarks, wrong ->
        val records = attempts.map { attempt ->
            AttemptRecord(
                contentKey = attempt.topicId,
                level = CurriculumCatalog.topicForKey(attempt.topicId).level,
                correct = attempt.correct,
                total = attempt.total
            )
        }
        val analytics = ExamAnalytics.compute(records, CurriculumCatalog.contentKeyCount)
        val weakTopics = analytics.weakest
            .map { CurriculumCatalog.topicForKey(it.key) }
            .distinctBy { it.contentKey }
        PracticeHubState(
            weakTopics = weakTopics,
            bookmarkCount = bookmarks.size,
            wrongCount = wrong.size
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        PracticeHubState()
    )
}
