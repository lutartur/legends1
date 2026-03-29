package com.legends.game.engine

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GameEngineTest {

    private val engine = GameEngine()

    @Test
    fun `initial phase is IDLE`() {
        assertEquals(GamePhase.IDLE, engine.snapshot.value.phase)
    }

    @Test
    fun `reset returns to IDLE`() = runTest {
        engine.reset()
        assertEquals(GamePhase.IDLE, engine.snapshot.value.phase)
    }

    // TODO: add tests for start, pause, resume, tick logic
}
