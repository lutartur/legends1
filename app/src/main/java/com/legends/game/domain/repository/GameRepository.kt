package com.legends.game.domain.repository

import com.legends.game.domain.model.GameResult
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun saveResult(result: GameResult)
    fun getLeaderboard(limit: Int = 100): Flow<List<GameResult>>
}
