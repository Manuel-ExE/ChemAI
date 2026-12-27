package com.chemai.learn.data.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "chemai_prefs")

/**
 * Lightweight, offline preferences store (Jetpack DataStore).
 * Persists across restarts. No cloud dependency.
 */
class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val LAST_OPENED = longPreferencesKey("last_opened_at")
        val OPEN_COUNT = longPreferencesKey("open_count")
    }

    val themeMode: Flow<ThemeMode> = context.dataStore.data.map { prefs ->
        val stored = prefs[Keys.THEME_MODE]
        ThemeMode.entries.firstOrNull { it.name == stored } ?: ThemeMode.SYSTEM
    }

    val lastOpenedAt: Flow<Long> = context.dataStore.data.map { it[Keys.LAST_OPENED] ?: 0L }

    val openCount: Flow<Long> = context.dataStore.data.map { it[Keys.OPEN_COUNT] ?: 0L }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    /** Records that the app was opened; returns the new open count. */
    suspend fun registerOpen(now: Long): Long {
        var count = 0L
        context.dataStore.edit { prefs ->
            count = (prefs[Keys.OPEN_COUNT] ?: 0L) + 1L
            prefs[Keys.OPEN_COUNT] = count
            prefs[Keys.LAST_OPENED] = now
        }
        return count
    }
}
