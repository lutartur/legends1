package com.legends.game.presentation.screens.menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.legends.game.R
import com.legends.game.presentation.components.LegendButton
import com.legends.game.presentation.theme.LegendTheme

@Composable
fun MenuScreen(
    onPlay: () -> Unit,
    onSettings: () -> Unit,
    onLeaderboard: () -> Unit,
    viewModel: MenuViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    MenuContent(
        state         = state,
        onPlay        = onPlay,
        onSettings    = onSettings,
        onLeaderboard = onLeaderboard,
    )
}

@Composable
private fun MenuContent(
    state: MenuUiState,
    onPlay: () -> Unit,
    onSettings: () -> Unit,
    onLeaderboard: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color    = MaterialTheme.colorScheme.surface
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            // Top-right action row
            Column(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 48.dp, end = 16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                IconButton(onClick = onLeaderboard) {
                    Icon(Icons.Default.Leaderboard, contentDescription = stringResource(R.string.menu_leaderboard))
                }
                IconButton(onClick = onSettings) {
                    Icon(Icons.Default.Settings, contentDescription = stringResource(R.string.menu_settings))
                }
            }

            // Centre content
            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .widthIn(max = 320.dp)
                    .padding(horizontal = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text  = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.primary,
                )

                Spacer(Modifier.height(64.dp))

                if (state.hasSavedGame) {
                    LegendButton(
                        text    = stringResource(R.string.menu_continue),
                        onClick = onPlay,
                    )
                    Spacer(Modifier.height(12.dp))
                }

                LegendButton(
                    text    = stringResource(R.string.menu_play),
                    onClick = onPlay,
                )

                if (state.bestScore > 0) {
                    Spacer(Modifier.height(24.dp))
                    Text(
                        text  = "${stringResource(R.string.game_score)}: ${state.bestScore}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MenuPreview() {
    LegendTheme {
        MenuContent(
            state         = MenuUiState(bestScore = 42_000L, hasSavedGame = false, isLoading = false),
            onPlay        = {},
            onSettings    = {},
            onLeaderboard = {},
        )
    }
}
