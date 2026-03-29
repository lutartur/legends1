package com.legends.game.engine

/** Lifecycle phase of the game loop. */
enum class GamePhase { IDLE, RUNNING, PAUSED, GAME_OVER, VICTORY }

/**
 * Immutable snapshot of the game state — emitted to the UI layer every frame.
 * Keeping it data-class ensures UI diffs are cheap via `equals`.
 */
data class GameSnapshot(
    val phase:     GamePhase = GamePhase.IDLE,
    val score:     Long      = 0L,
    val level:     Int       = 1,
    val lives:     Int       = 3,
    val tickMillis: Long     = 0L,   // monotonic ms since game started
)
