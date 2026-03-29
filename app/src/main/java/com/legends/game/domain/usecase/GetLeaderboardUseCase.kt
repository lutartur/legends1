package com.legends.game.domain.usecase

import com.legends.game.domain.model.GameResult
import com.legends.game.domain.repository.GameRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLeaderboardUseCase @Inject constructor(
    private val repository: GameRepository,
) {
    operator fun invoke(limit: Int = 100): Flow<List<GameResult>> =
        repository.getLeaderboard(limit)
}
