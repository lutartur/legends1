package com.legends.game.data.repository

import com.legends.game.domain.model.GameResult
import com.legends.game.domain.repository.GameRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class GameRepositoryImpl @Inject constructor(
    // TODO: inject local DB (Room) and/or Play Games leaderboard client
) : GameRepository {

    override suspend fun saveResult(result: GameResult) {
        // TODO: persist to Room + submit to Play Games leaderboard
    }

    override fun getLeaderboard(limit: Int): Flow<List<GameResult>> {
        // TODO: return Room flow + merge with Play Games scores
        return flowOf(emptyList())
    }
}
