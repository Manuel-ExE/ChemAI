package com.chemai.learn.ui.screens.lesson

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chemai.learn.chem.content.curriculum.ChemTopic
import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import com.chemai.learn.chem.content.curriculum.LessonView
import com.chemai.learn.data.local.LearningRepository
import com.chemai.learn.domain.mastery.MasteryCalculator
import com.chemai.learn.domain.mastery.MasteryInput
import com.chemai.learn.domain.mastery.MasteryLevel
import com.chemai.learn.domain.srs.ReviewRating
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Backs a single lesson page: the assembled [LessonView], whether the lesson is
 * completed and the demonstrated mastery for the underlying concept.
 */
class LessonViewModel(
    private val repository: LearningRepository,
    private val topicId: String
) : ViewModel() {

    val topic: ChemTopic? = CurriculumCatalog.resolveTopic(topicId)
    val lesson: LessonView? = CurriculumCatalog.lesson(topicId)

    val completed: StateFlow<Boolean> = repository.lessonProgress
        .map { list -> list.any { it.topicId == topicId && it.completed } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    val mastery: StateFlow<MasteryLevel?> = combine(
        repository.lessonProgress,
        repository.quizAttempts,
        repository.reviews
    ) { progress, attempts, reviews ->
        val key = topic?.contentKey
        if (key == null) {
            null
        } else {
            val done = progress.any { it.topicId == topicId && it.completed }
            val att = attempts.filter { CurriculumCatalog.contentKeyOf(it.topicId) == key }
            val rev = reviews.filter { CurriculumCatalog.contentKeyOf(it.topicId) == key }
            if (!done && att.isEmpty() && rev.isEmpty()) {
                null
            } else {
                MasteryCalculator.levelFor(
                    MasteryInput(
                        lessonCompleted = done,
                        quizCorrect = att.sumOf { it.correct },
                        quizTotal = att.sumOf { it.total },
                        cardsReviewed = rev.size,
                        cardsCorrect = rev.count {
                            it.rating == ReviewRating.GOOD.name || it.rating == ReviewRating.EASY.name
                        }
                    )
                )
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun markCompleted() {
        viewModelScope.launch { repository.markLessonCompleted(topicId) }
    }
}
