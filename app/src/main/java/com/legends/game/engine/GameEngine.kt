package com.legends.game.engine

import com.legends.game.domain.model.TutorialStep
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GameEngine @Inject constructor(
    private val cardDrop: CardDropEngine,
    private val spawner: MonsterSpawner,
) {
    private val engineScope = CoroutineScope(SupervisorJob())

    private val _snapshot = MutableStateFlow(GameSnapshot())
    val snapshot: StateFlow<GameSnapshot> = _snapshot.asStateFlow()

    private val loop = GameLoop(onTick = ::tick)

    // ── Lifecycle ────────────────────────────────────────────────────────────

    fun startTutorial() {
        if (_snapshot.value.phase != GamePhase.IDLE) return
        _snapshot.value = GameSnapshot(phase = GamePhase.TUTORIAL)
        loop.start(engineScope)
    }

    fun pause()  {
        loop.stop()
        update { it.copy(phase = GamePhase.PAUSED) }
    }

    fun resume() {
        update { it.copy(phase = GamePhase.PLAYING) }
        loop.start(engineScope)
    }

    fun reset()  {
        loop.stop()
        _snapshot.value = GameSnapshot()
    }

    // ── Player actions ───────────────────────────────────────────────────────

    /** Player taps the summoning circle — spends 1 Tap, advances circle progress. */
    fun tapCircle() {
        val s = _snapshot.value
        if (s.taps <= 0L) return
        if (s.pendingChest != null) return       // Must open pending chest first

        val newProgress = s.circleProgress + 1
        val chestReady  = newProgress >= s.circleCost

        val chest = if (chestReady) cardDrop.rollChestRarity(s.circleLevel) else null

        val nextTutorial = when {
            chestReady && s.tutorialStep == TutorialStep.TAP_CIRCLE_10   -> TutorialStep.OPEN_FIRST_CHEST
            chestReady && s.tutorialStep == TutorialStep.TAP_CIRCLE_25   -> TutorialStep.OPEN_SECOND_CHEST
            else -> s.tutorialStep
        }

        update {
            it.copy(
                taps           = it.taps - 1,
                circleProgress = if (chestReady) 0 else newProgress,
                pendingChest   = chest ?: it.pendingChest,
                tutorialStep   = nextTutorial,
            )
        }
    }

    /** Player taps the pending chest to open it. */
    fun openChest() {
        val s = _snapshot.value
        val chest = s.pendingChest ?: return
        val card  = cardDrop.openChest(chest)

        val nextTutorial = when (s.tutorialStep) {
            TutorialStep.OPEN_FIRST_CHEST  -> TutorialStep.PLACE_FIRST_CARD
            TutorialStep.OPEN_SECOND_CHEST -> TutorialStep.PLACE_SECOND_CARD
            else -> s.tutorialStep
        }

        // Advance circle cost after first chest in tutorial
        val newCost = if (s.tutorialStep == TutorialStep.OPEN_FIRST_CHEST) 25 else s.circleCost

        update {
            it.copy(
                pendingChest = null,
                ownedCards   = it.ownedCards + card,
                tutorialStep = nextTutorial,
                circleCost   = newCost,
            )
        }
    }

    /** Player drags/taps a card from hand to the battlefield. */
    fun placeCard(cardId: String) {
        val s = _snapshot.value
        val card = s.ownedCards.find { it.id == cardId } ?: return

        val nextTutorial = when (s.tutorialStep) {
            TutorialStep.PLACE_FIRST_CARD  -> TutorialStep.WATCH_BATTLE
            TutorialStep.PLACE_SECOND_CARD -> TutorialStep.TAP_CIRCLE_25
            else -> s.tutorialStep
        }

        val monster = if (s.currentMonster == null) spawner.spawn(s.monstersKilled) else s.currentMonster
        val newPhase = if (s.phase == GamePhase.TUTORIAL && nextTutorial == TutorialStep.WATCH_BATTLE)
            GamePhase.TUTORIAL else s.phase

        update {
            it.copy(
                ownedCards      = it.ownedCards - card,
                fieldCards      = it.fieldCards + card,
                currentMonster  = monster,
                tutorialStep    = nextTutorial,
                phase           = newPhase,
            )
        }
    }

    // ── Game tick ────────────────────────────────────────────────────────────

    private suspend fun tick(deltaMs: Long) {
        val s = _snapshot.value
        if (s.phase != GamePhase.TUTORIAL && s.phase != GamePhase.PLAYING) return
        if (s.fieldCards.isEmpty() || s.currentMonster == null) return

        val deltaSec     = deltaMs / 1000f
        val totalDps     = s.fieldCards.sumOf { it.damagePerSec.toDouble() }.toFloat()
        val damageDealt  = totalDps * deltaSec

        val updatedMonster = s.currentMonster.copy(
            currentHp = s.currentMonster.currentHp - damageDealt
        )

        if (updatedMonster.isDead) {
            val earned    = updatedMonster.tapDrop.toLong()
            val killed    = s.monstersKilled + 1
            val next      = spawner.spawn(killed)

            // After killing first monster advance tutorial to TAP_CIRCLE_25 step
            val nextTutorial = if (s.tutorialStep == TutorialStep.WATCH_BATTLE)
                TutorialStep.TAP_CIRCLE_25 else s.tutorialStep

            val nextPhase = if (nextTutorial == TutorialStep.TAP_CIRCLE_25 &&
                s.phase == GamePhase.TUTORIAL) GamePhase.PLAYING else s.phase

            update {
                it.copy(
                    taps           = it.taps + earned,
                    totalTapsEarned = it.totalTapsEarned + earned,
                    currentMonster = next,
                    monstersKilled = killed,
                    tutorialStep   = nextTutorial,
                    phase          = nextPhase,
                    tickMillis     = it.tickMillis + deltaMs,
                )
            }
        } else {
            update {
                it.copy(
                    currentMonster = updatedMonster,
                    tickMillis     = it.tickMillis + deltaMs,
                )
            }
        }
    }

    // ── Helper ───────────────────────────────────────────────────────────────

    private fun update(transform: (GameSnapshot) -> GameSnapshot) {
        _snapshot.value = transform(_snapshot.value)
    }
}
