package com.legends.game.presentation.screens.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.legends.game.R
import com.legends.game.presentation.theme.LegendTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.settings_title)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.common_back)
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            SettingsToggleItem(
                label     = stringResource(R.string.settings_sound),
                checked   = state.isSoundEnabled,
                onToggle  = viewModel::toggleSound,
            )
            SettingsToggleItem(
                label     = stringResource(R.string.settings_music),
                checked   = state.isMusicEnabled,
                onToggle  = viewModel::toggleMusic,
            )
            SettingsToggleItem(
                label     = stringResource(R.string.settings_vibration),
                checked   = state.isVibrationEnabled,
                onToggle  = viewModel::toggleVibration,
            )
        }
    }
}

@Composable
private fun SettingsToggleItem(
    label: String,
    checked: Boolean,
    onToggle: () -> Unit,
) {
    ListItem(
        headlineContent  = { Text(label) },
        trailingContent  = {
            Switch(checked = checked, onCheckedChange = { onToggle() })
        }
    )
}

@Preview
@Composable
private fun SettingsPreview() {
    LegendTheme {
        SettingsScreen(onNavigateBack = {})
    }
}
