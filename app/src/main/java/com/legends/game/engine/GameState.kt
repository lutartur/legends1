package com.legends.game.engine

import com.legends.game.domain.model.ChestRarity
import com.legends.game.domain.model.Monster
import com.legends.game.domain.model.TutorialStep
import com.legends.game.domain.model.WeaponCard

enum class GamePhase { IDLE, TUTORIAL, PLAYING, PAUSED }

data class GameSnapshot(
    val phase: GamePhase = GamePhase.IDLE,
    val tickMillis: Long = 0L,

    // ── Tap currency ────────────────────────────────────────────────────────
    val taps: Long = 50L,              // Start with 50 taps for tutorial
    val totalTapsEarned: Long = 50L,

    // ── Summoning Circle ────────────────────────────────────────────────────
    val circleProgress: Int = 0,       // Taps applied to current activation
    val circleCost: Int = 10,          // Taps needed to generate a chest
    val circleLevel: Int = 1,          // Affects rare chest chances

    // ── Cards ───────────────────────────────────────────────────────────────
    val ownedCards: List<WeaponCard> = emptyList(),
    val fieldCards: List<WeaponCard> = emptyList(),

    // ── Battle ──────────────────────────────────────────────────────────────
    val currentMonster: Monster? = null,
    val monstersKilled: Int = 0,

    // ── Chest waiting to be opened ──────────────────────────────────────────
    val pendingChest: ChestRarity? = null,

    // ── Tutorial ────────────────────────────────────────────────────────────
    val tutorialStep: TutorialStep = TutorialStep.TAP_CIRCLE_10,
)
