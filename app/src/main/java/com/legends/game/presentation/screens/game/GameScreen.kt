package com.legends.game.presentation.screens.game

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.legends.game.R
import com.legends.game.engine.GamePhase

@Composable
fun GameScreen(
    onNavigateBack: () -> Unit,
    viewModel: GameViewModel = hiltViewModel(),
) {
    val snapshot by viewModel.snapshot.collectAsStateWithLifecycle()
    var showQuitDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { viewModel.startGame() }

    BackHandler {
        if (snapshot.phase == GamePhase.RUNNING) {
            viewModel.pause()
        }
        showQuitDialog = true
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color    = MaterialTheme.colorScheme.surface,
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            // --- Game canvas ---
            Canvas(modifier = Modifier.fillMaxSize()) {
                // TODO: delegate drawing to RenderSystem
                // renderSystem.draw(this, snapshot)
            }

            // --- HUD overlay ---
            GameHud(
                score     = snapshot.score,
                level     = snapshot.level,
                lives     = snapshot.lives,
                isPaused  = snapshot.phase == GamePhase.PAUSED,
                onPause   = viewModel::pause,
                onResume  = viewModel::resume,
                onQuit    = { showQuitDialog = true },
            )
        }
    }

    // Quit confirmation dialog
    if (showQuitDialog) {
        AlertDialog(
            onDismissRequest = {
                showQuitDialog = false
                viewModel.resume()
            },
            title   = { Text(stringResource(R.string.dialog_quit_title)) },
            text    = { Text(stringResource(R.string.dialog_quit_message)) },
            confirmButton = {
                TextButton(onClick = {
                    showQuitDialog = false
                    viewModel.quit()
                    onNavigateBack()
                }) { Text(stringResource(R.string.common_yes)) }
            },
            dismissButton = {
                TextButton(onClick = {
                    showQuitDialog = false
                    viewModel.resume()
                }) { Text(stringResource(R.string.common_no)) }
            }
        )
    }
}
