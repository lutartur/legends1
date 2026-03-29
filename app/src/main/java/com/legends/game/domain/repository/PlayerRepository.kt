package com.legends.game.domain.repository

import com.legends.game.domain.model.Player
import kotlinx.coroutines.flow.Flow

interface PlayerRepository {
    fun getPlayer(): Flow<Player?>
    suspend fun savePlayer(player: Player)
}
