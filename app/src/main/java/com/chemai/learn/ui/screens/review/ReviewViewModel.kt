package com.chemai.learn.ui.screens.review

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chemai.learn.data.local.FlashcardStateEntity
import com.chemai.learn.data.local.LearningRepository
import com.chemai.learn.domain.common.DayMath
import com.chemai.learn.domain.srs.ReviewRating
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/** One card currently being reviewed. */
data class ReviewCard(
    val cardId: String,
    val front: String,
    val back: String
)

/** State of the daily review session. */
data class ReviewState(
    val loading: Boolean = true,
    val total: Int = 0,
    val position: Int = 0,
    val current: ReviewCard? = null,
    val reviewed: Int = 0,
    val finished: Boolean = false
)

/**
 * Drives the offline spaced-repetition session: loads the cards due today,
 * presents them one at a time and persists each grade. The scheduling maths is
 * in [com.chemai.learn.domain.srs.SpacedRepetition]; this class only wires it to
 * the store, so review state survives app restarts (it lives in Room).
 */
class ReviewViewModel(private val repository: LearningRepository) : ViewModel() {

    private val today: Long = DayMath.todayEpochDay()

    private val _state = MutableStateFlow(ReviewState())
    val state: StateFlow<ReviewState> = _state.asStateFlow()

    private var deck: List<FlashcardStateEntity> = emptyList()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            deck = repository.dueCards(today)
            _state.value = ReviewState(
                loading = false,
                total = deck.size,
                position = 0,
                current = deck.firstOrNull()?.toReviewCard(),
                reviewed = 0,
                finished = deck.isEmpty()
            )
        }
    }

    /** Applies a grade to the current card, then advances the queue. */
    fun grade(rating: ReviewRating) {
        val index = _state.value.position
        val card = deck.getOrNull(index) ?: return
        viewModelScope.launch { repository.grade(card, rating, today) }
        val next = index + 1
        _state.value = _state.value.copy(
            position = next,
            current = deck.getOrNull(next)?.toReviewCard(),
            reviewed = _state.value.reviewed + 1,
            finished = next >= deck.size
        )
    }
}

private fun FlashcardStateEntity.toReviewCard(): ReviewCard =
    ReviewCard(cardId = cardId, front = front, back = back)
