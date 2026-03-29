package com.legends.game.domain.model

enum class CardRarity(
    val damageMultiplier: Float,
    val incomeMultiplier: Float,
    val colorHex: Long,
) {
    COMMON   (damageMultiplier = 1f,  incomeMultiplier = 1f,  colorHex = 0xFF9E9E9E),
    RARE     (damageMultiplier = 3f,  incomeMultiplier = 3f,  colorHex = 0xFF2196F3),
    EPIC     (damageMultiplier = 8f,  incomeMultiplier = 8f,  colorHex = 0xFF9C27B0),
    LEGENDARY(damageMultiplier = 20f, incomeMultiplier = 20f, colorHex = 0xFFFFB300),
}
