package com.legends.game.domain.model

enum class WeaponType(
    val baseDamagePerSec: Float,
    val baseOfflineIncomePerHour: Float,
) {
    SWORD  (baseDamagePerSec = 5f,  baseOfflineIncomePerHour = 10f),
    AXE    (baseDamagePerSec = 8f,  baseOfflineIncomePerHour = 7f),
    BOW    (baseDamagePerSec = 4f,  baseOfflineIncomePerHour = 14f),
    STAFF  (baseDamagePerSec = 6f,  baseOfflineIncomePerHour = 12f),
    DAGGER (baseDamagePerSec = 3f,  baseOfflineIncomePerHour = 8f),
}
