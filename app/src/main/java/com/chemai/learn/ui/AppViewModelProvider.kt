package com.chemai.learn.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.chemai.learn.ChemAiApplication
import com.chemai.learn.ui.screens.progress.ProgressViewModel
import com.chemai.learn.ui.screens.tutor.TutorViewModel

/** Wires ViewModels to the manual [com.chemai.learn.di.AppContainer]. */
object AppViewModelProvider {

    val Factory = viewModelFactory {
        initializer {
            TutorViewModel(chemAiApplication().container.chemAiClient)
        }
        initializer {
            ProgressViewModel(chemAiApplication().container.studySessionRepository)
        }
    }
}

private fun CreationExtras.chemAiApplication(): ChemAiApplication =
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as ChemAiApplication
