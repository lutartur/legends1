package com.legends.game.engine

import androidx.compose.ui.unit.IntSize
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

private const val TARGET_FPS  = 60
private const val FRAME_MS    = 1_000L / TARGET_FPS

/**
 * Fixed-timestep game loop running on a coroutine.
 * Calls [onTick] every ~16ms with the elapsed delta in milliseconds.
 */
class GameLoop(
    private val onTick: suspend (deltaMs: Long) -> Unit,
) {
    private var job: Job? = null

    fun start(scope: CoroutineScope) {
        if (job?.isActive == true) return
        job = scope.launch {
            var lastTime = System.currentTimeMillis()
            while (isActive) {
                val now   = System.currentTimeMillis()
                val delta = now - lastTime
                lastTime  = now
                onTick(delta)
                val elapsed = System.currentTimeMillis() - now
                val sleep   = FRAME_MS - elapsed
                if (sleep > 0) delay(sleep)
            }
        }
    }

    fun stop() {
        job?.cancel()
        job = null
    }
}
