package com.legends.game.domain.model

data class GameResult(
    val playerId:    String,
    val score:       Long,
    val level:       Int,
    val durationMs:  Long,
    val timestampMs: Long = System.currentTimeMillis(),
)
