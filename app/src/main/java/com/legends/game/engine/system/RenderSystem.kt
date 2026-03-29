package com.legends.game.engine.system

import androidx.compose.ui.graphics.drawscope.DrawScope
import com.legends.game.engine.GameSnapshot
import javax.inject.Inject

/**
 * Translates the current [GameSnapshot] into draw calls on a Compose [DrawScope].
 * Called from the game Canvas composable every recomposition frame.
 */
class RenderSystem @Inject constructor() {

    fun draw(scope: DrawScope, snapshot: GameSnapshot) {
        // TODO: draw game entities based on snapshot state
        // e.g. scope.drawCircle(...), scope.drawImage(...)
    }
}
