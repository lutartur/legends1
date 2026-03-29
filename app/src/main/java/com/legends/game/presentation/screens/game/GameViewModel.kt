package com.legends.game.presentation.screens.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.legends.game.engine.GameEngine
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
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), engine.snapshot.value)

    fun startTutorial() = engine.startTutorial()
    fun tapCircle()     = engine.tapCircle()
    fun openChest()     = engine.openChest()
    fun placeCard(id: String) = engine.placeCard(id)
    fun pause()         = engine.pause()
    fun resume()        = engine.resume()

    override fun onCleared() {
        super.onCleared()
        engine.pause()
    }
}
