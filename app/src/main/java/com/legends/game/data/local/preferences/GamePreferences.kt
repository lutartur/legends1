package com.legends.game.data.local.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.legends.game.domain.model.Settings
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "game_prefs")

@Singleton
class GamePreferences @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private object Keys {
        val SOUND_ENABLED     = booleanPreferencesKey("sound_enabled")
        val MUSIC_ENABLED     = booleanPreferencesKey("music_enabled")
        val VIBRATION_ENABLED = booleanPreferencesKey("vibration_enabled")
        val LANGUAGE_CODE     = stringPreferencesKey("language_code")
    }

    fun getSettings(): Flow<Settings> = context.dataStore.data.map { prefs ->
        Settings(
            isSoundEnabled     = prefs[Keys.SOUND_ENABLED]     ?: true,
            isMusicEnabled     = prefs[Keys.MUSIC_ENABLED]     ?: true,
            isVibrationEnabled = prefs[Keys.VIBRATION_ENABLED] ?: true,
            languageCode       = prefs[Keys.LANGUAGE_CODE]     ?: "",
        )
    }

    suspend fun saveSettings(settings: Settings) {
        context.dataStore.edit { prefs ->
            prefs[Keys.SOUND_ENABLED]     = settings.isSoundEnabled
            prefs[Keys.MUSIC_ENABLED]     = settings.isMusicEnabled
            prefs[Keys.VIBRATION_ENABLED] = settings.isVibrationEnabled
            prefs[Keys.LANGUAGE_CODE]     = settings.languageCode
        }
    }
}
