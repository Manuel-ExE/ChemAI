package com.chemai.learn.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.chemai.learn.ChemAiApplication
import com.chemai.learn.ui.learning.LearningViewModel
import com.chemai.learn.ui.screens.exam.ExamPrepViewModel
import com.chemai.learn.ui.screens.exam.ExamSessionViewModel
import com.chemai.learn.ui.screens.lesson.LessonViewModel
import com.chemai.learn.ui.screens.lesson.TopicQuizViewModel
import com.chemai.learn.ui.screens.practice.PracticeHubViewModel
import com.chemai.learn.ui.screens.progress.ProgressViewModel
import com.chemai.learn.ui.screens.review.ReviewViewModel
import com.chemai.learn.ui.screens.revision.RevisionViewModel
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
        initializer {
            LearningViewModel(chemAiApplication().container.learningRepository)
        }
        initializer {
            ReviewViewModel(chemAiApplication().container.learningRepository)
        }
        initializer {
            ExamPrepViewModel(chemAiApplication().container.learningRepository)
        }
        initializer {
            RevisionViewModel(chemAiApplication().container.learningRepository)
        }
        initializer {
            PracticeHubViewModel(chemAiApplication().container.learningRepository)
        }
    }

    /** Factory for a single lesson, parameterised by its topic id. */
    fun lessonFactory(topicId: String): ViewModelProvider.Factory = viewModelFactory {
        initializer {
            LessonViewModel(chemAiApplication().container.learningRepository, topicId)
        }
    }

    /** Factory for the topic quiz, parameterised by its topic id. */
    fun quizFactory(topicId: String): ViewModelProvider.Factory = viewModelFactory {
        initializer {
            TopicQuizViewModel(chemAiApplication().container.learningRepository, topicId)
        }
    }

    /** Factory for a timed examination session, parameterised by the board. */
    fun examSessionFactory(boardKey: String): ViewModelProvider.Factory = viewModelFactory {
        initializer {
            ExamSessionViewModel(chemAiApplication().container.learningRepository, boardKey)
        }
    }
}

private fun CreationExtras.chemAiApplication(): ChemAiApplication =
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as ChemAiApplication
