package com.legends.game.presentation.screens.leaderboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LeaderboardEntry(
    val rank: Int,
    val playerName: String,
    val score: Long,
)

sealed interface LeaderboardUiState {
    data object Loading : LeaderboardUiState
    data object Empty   : LeaderboardUiState
    data class  Success(val entries: List<LeaderboardEntry>) : LeaderboardUiState
    data class  Error(val message: String)                  : LeaderboardUiState
}

@HiltViewModel
class LeaderboardViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow<LeaderboardUiState>(LeaderboardUiState.Loading)
    val uiState: StateFlow<LeaderboardUiState> = _uiState.asStateFlow()

    init {
        loadLeaderboard()
    }

    fun loadLeaderboard() {
        viewModelScope.launch {
            _uiState.value = LeaderboardUiState.Loading
            // TODO: inject GetLeaderboardUseCase and call it
            _uiState.value = LeaderboardUiState.Empty
        }
    }
}
