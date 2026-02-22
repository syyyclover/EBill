package com.ebill.app.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "ebill_settings")

class PreferencesManager(private val context: Context) {

    companion object {
        val AI_ENABLED_KEY = booleanPreferencesKey("ai_enabled")
        val DARK_THEME_KEY = booleanPreferencesKey("dark_theme")
    }

    val isAiEnabled: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[AI_ENABLED_KEY] ?: false
    }

    val isDarkTheme: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[DARK_THEME_KEY] ?: false
    }

    suspend fun setAiEnabled(enabled: Boolean) {
        context.dataStore.edit { it[AI_ENABLED_KEY] = enabled }
    }

    suspend fun setDarkTheme(dark: Boolean) {
        context.dataStore.edit { it[DARK_THEME_KEY] = dark }
    }
}
