package com.legends.game.domain.model

data class Player(
    val id: String,
    val name: String,
    val bestScore: Long  = 0L,
    val totalGames: Int  = 0,
)
