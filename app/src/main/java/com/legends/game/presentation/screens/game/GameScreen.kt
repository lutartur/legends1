package com.legends.game.presentation.screens.game

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.legends.game.R
import com.legends.game.domain.model.TutorialStep
import com.legends.game.engine.GamePhase

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    onNavigateBack: () -> Unit,
    viewModel: GameViewModel = hiltViewModel(),
) {
    val snapshot by viewModel.snapshot.collectAsStateWithLifecycle()
    var showQuitDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        if (snapshot.phase == GamePhase.IDLE) viewModel.startTutorial()
    }

    BackHandler {
        viewModel.pause()
        showQuitDialog = true
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text(
                            text  = stringResource(R.string.taps_label, snapshot.taps),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Text(
                            text  = stringResource(R.string.circle_level, snapshot.circleLevel),
                            style = MaterialTheme.typography.titleMedium,
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {
                        viewModel.pause()
                        showQuitDialog = true
                    }) {
                        Icon(Icons.Default.Pause, contentDescription = stringResource(R.string.game_pause))
                    }
                }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                // ── Tutorial hint ──────────────────────────────────────────
                if (snapshot.tutorialStep != TutorialStep.COMPLETE) {
                    TutorialHint(step = snapshot.tutorialStep)
                    Spacer(Modifier.height(8.dp))
                }

                // ── Monster area ───────────────────────────────────────────
                snapshot.currentMonster?.let { monster ->
                    MonsterView(
                        monster  = monster,
                        modifier = Modifier.fillMaxWidth(),
                    )
                } ?: Spacer(Modifier.height(80.dp))

                Spacer(Modifier.height(8.dp))

                // ── Cards on battlefield ───────────────────────────────────
                FieldCardsRow(
                    fieldCards = snapshot.fieldCards,
                    modifier   = Modifier.fillMaxWidth(),
                )

                Spacer(Modifier.height(8.dp))

                // ── Cards in hand ──────────────────────────────────────────
                HandCardsRow(
                    ownedCards  = snapshot.ownedCards,
                    onPlaceCard = viewModel::placeCard,
                    modifier    = Modifier.fillMaxWidth(),
                )

                Spacer(Modifier.weight(1f))

                // ── Summoning Circle ───────────────────────────────────────
                SummoningCircle(
                    progress = snapshot.circleProgress,
                    cost     = snapshot.circleCost,
                    taps     = snapshot.taps,
                    onTap    = viewModel::tapCircle,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(bottom = 24.dp),
                )
            }

            // ── Chest overlay ──────────────────────────────────────────────
            snapshot.pendingChest?.let { chest ->
                ChestRevealOverlay(
                    chest  = chest,
                    onOpen = viewModel::openChest,
                )
            }
        }
    }

    // ── Quit dialog ────────────────────────────────────────────────────────
    if (showQuitDialog) {
        AlertDialog(
            onDismissRequest = {
                showQuitDialog = false
                viewModel.resume()
            },
            title   = { Text(stringResource(R.string.dialog_quit_title)) },
            text    = { Text(stringResource(R.string.dialog_quit_message)) },
            confirmButton = {
                TextButton(onClick = { showQuitDialog = false; onNavigateBack() }) {
                    Text(stringResource(R.string.common_yes))
                }
            },
            dismissButton = {
                TextButton(onClick = { showQuitDialog = false; viewModel.resume() }) {
                    Text(stringResource(R.string.common_no))
                }
            },
        )
    }
}
