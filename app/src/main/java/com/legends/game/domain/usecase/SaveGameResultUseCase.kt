package com.legends.game.domain.usecase

import com.legends.game.domain.model.GameResult
import com.legends.game.domain.repository.GameRepository
import javax.inject.Inject

class SaveGameResultUseCase @Inject constructor(
    private val repository: GameRepository,
) {
    suspend operator fun invoke(result: GameResult) = repository.saveResult(result)
}
