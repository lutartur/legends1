package com.legends.game.presentation.screens.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.legends.game.engine.GameEngine
import com.legends.game.engine.GamePhase
import com.legends.game.engine.GameSnapshot
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(
    private val engine: GameEngine,
) : ViewModel() {

    val snapshot: StateFlow<GameSnapshot> = engine.snapshot
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), GameSnapshot())

    fun startGame() = engine.start(viewModelScope)

    fun pause()  = engine.pause()
    fun resume() = engine.resume()
    fun quit()   = engine.reset()

    override fun onCleared() {
        super.onCleared()
        engine.reset()
    }
}
