package com.chemai.learn.di

import android.content.Context
import com.chemai.learn.data.ai.ChemAiClient
import com.chemai.learn.data.local.ChemAiDatabase
import com.chemai.learn.data.local.LearningRepository
import com.chemai.learn.data.local.StudySessionRepository
import com.chemai.learn.data.prefs.UserPreferencesRepository

/**
 * Manual dependency container (no DI framework — keeps the APK light).
 * Created once by [com.chemai.learn.ChemAiApplication].
 */
class AppContainer(context: Context) {

    private val appContext = context.applicationContext

    val database: ChemAiDatabase by lazy { ChemAiDatabase.build(appContext) }

    val studySessionRepository: StudySessionRepository by lazy {
        StudySessionRepository(database.studySessionDao())
    }

    val learningRepository: LearningRepository by lazy {
        LearningRepository(database.learningDao())
    }

    val preferencesRepository: UserPreferencesRepository by lazy {
        UserPreferencesRepository(appContext)
    }

    val chemAiClient: ChemAiClient by lazy { ChemAiClient() }
}
