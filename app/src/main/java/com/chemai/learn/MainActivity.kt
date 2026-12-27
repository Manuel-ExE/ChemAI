package com.chemai.learn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.chemai.learn.data.prefs.ThemeMode
import com.chemai.learn.ui.ChemAiApp
import com.chemai.learn.ui.theme.ChemAiTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private var sessionStartedAt: Long = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val container = (application as ChemAiApplication).container
        sessionStartedAt = System.currentTimeMillis()

        // Offline preference: record the open (DataStore).
        lifecycleScope.launch { container.preferencesRepository.registerOpen(sessionStartedAt) }

        setContent {
            val themeMode by container.preferencesRepository.themeMode
                .collectAsStateWithLifecycle(initialValue = ThemeMode.SYSTEM)

            val darkTheme = when (themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            ChemAiTheme(darkTheme = darkTheme) {
                ChemAiApp(
                    themeMode = themeMode,
                    onCycleTheme = {
                        lifecycleScope.launch {
                            container.preferencesRepository.setThemeMode(themeMode.next())
                        }
                    }
                )
            }
        }
    }

    override fun onStop() {
        super.onStop()
        // Offline store: record the study session length (Room).
        val duration = System.currentTimeMillis() - sessionStartedAt
        val repo = (application as ChemAiApplication).container.studySessionRepository
        lifecycleScope.launch { repo.record(startedAt = sessionStartedAt, durationMillis = duration) }
    }
}
