package com.chemai.learn.ui.screens.progress

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chemai.learn.data.local.StudySessionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

/**
 * Exposes the offline study-session stats stored in Room. No network access —
 * progress tracking is a purely offline feature.
 */
class ProgressViewModel(
    repository: StudySessionRepository
) : ViewModel() {

    val sessionCount: StateFlow<Int> = repository.sessionCount
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

    val totalDurationMillis: StateFlow<Long> = repository.totalDurationMillis
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0L)
}
