package com.legends.game.domain.model

enum class MonsterType(
    val baseHp: Float,
    val baseTapDrop: Int,
) {
    GOBLIN(baseHp = 50f,   baseTapDrop = 2),
    ORC   (baseHp = 150f,  baseTapDrop = 5),
    TROLL (baseHp = 400f,  baseTapDrop = 12),
    DRAGON(baseHp = 1200f, baseTapDrop = 40),
}
