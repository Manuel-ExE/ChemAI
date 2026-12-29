package com.chemai.learn.ui.screens.revision

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chemai.learn.chem.content.exam.ExamQuestion
import com.chemai.learn.chem.content.exam.ExamQuestionBank
import com.chemai.learn.data.local.LearningRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** A recorded wrong answer resolved back to its full question. */
data class RevisionItem(
    val wrongId: Long,
    val question: ExamQuestion,
    val chosenIndex: Int
)

/** The bookmarked questions and the wrong answers awaiting revision. */
data class RevisionState(
    val bookmarks: List<ExamQuestion> = emptyList(),
    val wrongAnswers: List<RevisionItem> = emptyList()
)

/**
 * Backs the revision screen: bookmarked questions and the questions the student
 * answered incorrectly. Both lists are resolved from the offline question bank
 * by their stable ids, so nothing but the ids is persisted.
 */
class RevisionViewModel(private val repository: LearningRepository) : ViewModel() {

    val state: StateFlow<RevisionState> = combine(
        repository.bookmarks,
        repository.wrongAnswers
    ) { bookmarks, wrong ->
        RevisionState(
            // Resolve the exact stored revision (Stage 6.2-D.3B): legacy rows
            // carry revision 1. Records whose (id, revision) cannot be
            // resolved are omitted from the display lists but are never
            // deleted or rewritten — the stored row is left untouched.
            bookmarks = bookmarks.mapNotNull {
                ExamQuestionBank.byIdAndRevision(it.questionId, it.questionRevision)
            },
            wrongAnswers = wrong.mapNotNull { entity ->
                ExamQuestionBank.byIdAndRevision(entity.questionId, entity.questionRevision)?.let {
                    RevisionItem(entity.id, it, entity.chosenIndex)
                }
            }
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        RevisionState()
    )

    fun removeBookmark(questionId: String) {
        viewModelScope.launch { repository.removeBookmark(questionId) }
    }

    fun removeWrong(id: Long) {
        viewModelScope.launch { repository.removeWrongAnswer(id) }
    }

    fun clearWrongAnswers() {
        viewModelScope.launch { repository.clearWrongAnswers() }
    }
}
