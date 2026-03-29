package com.legends.game.domain.model

data class Settings(
    val isSoundEnabled:     Boolean = true,
    val isMusicEnabled:     Boolean = true,
    val isVibrationEnabled: Boolean = true,
    val languageCode:       String  = "",   // empty = follow system
)
