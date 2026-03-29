package com.legends.game.domain.model

import java.util.UUID

data class Monster(
    val id: String = UUID.randomUUID().toString(),
    val type: MonsterType,
    val level: Int = 1,
    val maxHp: Float = type.baseHp * level,
    val currentHp: Float = type.baseHp * level,
) {
    val tapDrop: Int get() = type.baseTapDrop * level
    val hpFraction: Float get() = (currentHp / maxHp).coerceIn(0f, 1f)
    val isDead: Boolean get() = currentHp <= 0f
}
