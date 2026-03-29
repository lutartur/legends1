package com.legends.game.engine

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Central game engine — owns the game loop and mutable game state.
 * Injected as a singleton so it survives ViewModel recreation during config changes.
 */
@Singleton
class GameEngine @Inject constructor() {

    private val _snapshot = MutableStateFlow(GameSnapshot())
    val snapshot: StateFlow<GameSnapshot> = _snapshot.asStateFlow()

    private val loop = GameLoop(onTick = ::tick)

    // ---- Lifecycle -------------------------------------------------------

    fun start(scope: CoroutineScope) {
        if (_snapshot.value.phase == GamePhase.RUNNING) return
        _snapshot.value = GameSnapshot(phase = GamePhase.RUNNING)
        loop.start(scope)
    }

    fun pause() {
        if (_snapshot.value.phase != GamePhase.RUNNING) return
        loop.stop()
        _snapshot.value = _snapshot.value.copy(phase = GamePhase.PAUSED)
    }

    fun resume() {
        // Resume is called by the ViewModel which re-passes its scope
        // Actual loop restart happens via start() from the ViewModel after un-pausing
        _snapshot.value = _snapshot.value.copy(phase = GamePhase.RUNNING)
    }

    fun reset() {
        loop.stop()
        _snapshot.value = GameSnapshot()
    }

    // ---- Game tick -------------------------------------------------------

    private suspend fun tick(deltaMs: Long) {
        val current = _snapshot.value
        if (current.phase != GamePhase.RUNNING) return

        // TODO: update ECS systems here (physics, AI, collision, etc.)
        _snapshot.value = current.copy(
            tickMillis = current.tickMillis + deltaMs,
        )
    }
}
