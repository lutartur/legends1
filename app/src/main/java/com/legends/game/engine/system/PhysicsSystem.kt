package com.legends.game.engine.system

import com.legends.game.engine.GameSnapshot
import javax.inject.Inject

/**
 * Handles movement, collision detection, and physics resolution.
 * Called once per game tick with the delta time in milliseconds.
 */
class PhysicsSystem @Inject constructor() {

    fun update(snapshot: GameSnapshot, deltaMs: Long): GameSnapshot {
        // TODO: apply velocity, check collisions, resolve overlaps
        return snapshot
    }
}
