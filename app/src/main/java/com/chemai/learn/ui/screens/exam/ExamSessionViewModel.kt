package com.chemai.learn.ui.screens.exam

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chemai.learn.chem.content.exam.ExamQuestion
import com.chemai.learn.chem.content.exam.ExamQuestionBank
import com.chemai.learn.data.local.LearningRepository
import com.chemai.learn.domain.common.DayMath
import com.chemai.learn.domain.exam.ExamBoard
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Drives the timed examination simulator. [questions] is the paper drawn from
 * the offline question bank for the chosen board; [persist] records the result
 * so it contributes to analytics, mastery and the revision lists.
 */
class ExamSessionViewModel(
    private val repository: LearningRepository,
    boardKey: String
) : ViewModel() {

    val board: ExamBoard = ExamBoard.fromKey(boardKey)

    val questions: List<ExamQuestion> = ExamQuestionBank.paper(board)

    /** Ids of bookmarked questions, so the simulator can show the saved state. */
    val bookmarked: StateFlow<Set<String>> = repository.bookmarks
        .map { list -> list.map { it.questionId }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptySet())

    fun toggleBookmark(questionId: String, topicId: String, questionRevision: Int = 1) {
        viewModelScope.launch { repository.toggleBookmark(questionId, topicId, questionRevision) }
    }

    /**
     * Stores a finished paper: a board-level exam attempt, a per-concept quiz
     * attempt for each topic covered (so analytics and mastery see it) and one
     * wrong-answer entry per missed question (so it can be revised).
     */
    fun persist(chosen: List<Int?>, durationSeconds: Int) {
        val paper = questions
        viewModelScope.launch {
            val today = DayMath.todayEpochDay()
            var correct = 0
            val perKey = LinkedHashMap<String, IntArray>() // [correct, total]
            paper.forEachIndexed { index, question ->
                val pick = chosen.getOrNull(index)
                val isCorrect = pick == question.correctIndex
                if (isCorrect) correct++
                val slot = perKey.getOrPut(question.contentKey) { intArrayOf(0, 0) }
                slot[1]++
                if (isCorrect) {
                    slot[0]++
                } else {
                    // Store the actual revision presented to the student
                    // (Stage 6.2-D.3B), so the chosen index resolves against
                    // this revision's original ordered options.
                    repository.recordWrongAnswer(
                        question.id, question.topicId, pick ?: -1, today,
                        questionRevision = question.revision
                    )
                }
            }
            perKey.forEach { (key, counts) ->
                repository.recordQuiz(key, counts[0], counts[1], today)
            }
            repository.recordExamAttempt(board.name, correct, paper.size, durationSeconds, today)
        }
    }
}
