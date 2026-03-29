package com.legends.game.data.repository

import com.legends.game.data.local.preferences.GamePreferences
import com.legends.game.domain.model.Settings
import com.legends.game.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val prefs: GamePreferences,
) : SettingsRepository {

    override fun getSettings(): Flow<Settings> = prefs.getSettings()

    override suspend fun saveSettings(settings: Settings) = prefs.saveSettings(settings)
}
