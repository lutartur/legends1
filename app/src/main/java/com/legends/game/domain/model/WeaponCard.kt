package com.legends.game.domain.model

import java.util.UUID

data class WeaponCard(
    val id: String = UUID.randomUUID().toString(),
    val type: WeaponType,
    val rarity: CardRarity,
    val level: Int = 1,
) {
    val damagePerSec: Float
        get() = type.baseDamagePerSec * rarity.damageMultiplier * level

    val offlineIncomePerHour: Float
        get() = type.baseOfflineIncomePerHour * rarity.incomeMultiplier * level
}
