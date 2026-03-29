package com.legends.game.presentation.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val isSoundEnabled: Boolean     = true,
    val isMusicEnabled: Boolean     = true,
    val isVibrationEnabled: Boolean = true,
    val isLoading: Boolean          = true,
)

@HiltViewModel
class SettingsViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        loadSettings()
    }

    private fun loadSettings() {
        viewModelScope.launch {
            // TODO: inject GetSettingsUseCase and load from DataStore
            _uiState.value = SettingsUiState(isLoading = false)
        }
    }

    fun toggleSound()     { update { it.copy(isSoundEnabled     = !it.isSoundEnabled) } }
    fun toggleMusic()     { update { it.copy(isMusicEnabled     = !it.isMusicEnabled) } }
    fun toggleVibration() { update { it.copy(isVibrationEnabled = !it.isVibrationEnabled) } }

    private fun update(transform: (SettingsUiState) -> SettingsUiState) {
        viewModelScope.launch {
            _uiState.value = transform(_uiState.value)
            // TODO: call SaveSettingsUseCase
        }
    }
}
