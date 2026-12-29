package com.chemai.learn.ui.screens.lesson

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import com.chemai.learn.chem.content.curriculum.PracticeQuestion
import com.chemai.learn.data.local.LearningRepository
import com.chemai.learn.domain.common.DayMath
import kotlinx.coroutines.launch

/**
 * Supplies the offline question bank for a topic quiz and records the attempt
 * so it contributes to mastery. All grading logic is in QuizScorer (pure).
 */
class TopicQuizViewModel(
    private val repository: LearningRepository,
    private val topicId: String
) : ViewModel() {

    val questions: List<PracticeQuestion> =
        CurriculumCatalog.resolveTopic(topicId)?.let { CurriculumCatalog.currentPracticeFor(it) }.orEmpty()

    private val contentKey: String? = CurriculumCatalog.resolveTopic(topicId)?.contentKey

    fun recordResult(correct: Int, total: Int) {
        val key = contentKey ?: return
        viewModelScope.launch {
            repository.recordQuiz(key, correct, total, DayMath.todayEpochDay())
        }
    }
}
