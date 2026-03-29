package com.legends.game.data.repository

import com.legends.game.domain.model.Player
import com.legends.game.domain.repository.PlayerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class PlayerRepositoryImpl @Inject constructor(
    // TODO: inject DataStore / Room DAO
) : PlayerRepository {

    override fun getPlayer(): Flow<Player?> {
        // TODO: return persisted player or null
        return flowOf(null)
    }

    override suspend fun savePlayer(player: Player) {
        // TODO: persist player profile
    }
}
