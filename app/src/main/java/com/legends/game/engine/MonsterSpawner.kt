package com.legends.game.engine

import com.legends.game.domain.model.Monster
import com.legends.game.domain.model.MonsterType
import javax.inject.Inject

/**
 * Spawns the next monster based on how many have been killed.
 * Difficulty scales every 10 kills — new types unlock and level increases.
 */
class MonsterSpawner @Inject constructor() {

    fun spawn(monstersKilled: Int): Monster {
        val level     = (monstersKilled / 10) + 1
        val type      = typeForKillCount(monstersKilled)
        val scaledHp  = type.baseHp * level
        return Monster(type = type, level = level, maxHp = scaledHp, currentHp = scaledHp)
    }

    private fun typeForKillCount(killed: Int): MonsterType = when {
        killed >= 30 -> MonsterType.entries.random()         // All types in late game
        killed >= 20 -> if (killed % 3 == 0) MonsterType.TROLL  else MonsterType.ORC
        killed >= 10 -> if (killed % 2 == 0) MonsterType.ORC    else MonsterType.GOBLIN
        else         -> MonsterType.GOBLIN
    }
}
