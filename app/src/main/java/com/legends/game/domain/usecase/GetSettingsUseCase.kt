package com.legends.game.domain.usecase

import com.legends.game.domain.model.Settings
import com.legends.game.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSettingsUseCase @Inject constructor(
    private val repository: SettingsRepository,
) {
    operator fun invoke(): Flow<Settings> = repository.getSettings()
}
