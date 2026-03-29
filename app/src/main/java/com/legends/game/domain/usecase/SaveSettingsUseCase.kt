package com.legends.game.domain.usecase

import com.legends.game.domain.model.Settings
import com.legends.game.domain.repository.SettingsRepository
import javax.inject.Inject

class SaveSettingsUseCase @Inject constructor(
    private val repository: SettingsRepository,
) {
    suspend operator fun invoke(settings: Settings) = repository.saveSettings(settings)
}
