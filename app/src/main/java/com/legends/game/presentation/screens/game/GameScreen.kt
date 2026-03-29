package com.legends.game.presentation.screens.game

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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

    val stage = snapshot.monstersKilled / 10 + 1
    val wave  = snapshot.monstersKilled % 10 + 1

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Column(Modifier.fillMaxSize()) {

            // ── Top bar ─────────────────────────────────────────────────────
            LegendTopBar(
                taps          = snapshot.taps,
                xpFraction    = if (snapshot.circleCost > 0)
                                    snapshot.circleProgress.toFloat() / snapshot.circleCost
                                else 0f,
                onEventsClick = { /* TODO */ },
                onPauseClick  = { viewModel.pause(); showQuitDialog = true },
            )

            // ── Stage + monster HP ───────────────────────────────────────────
            StageMonsterBar(
                stage   = stage,
                wave    = wave,
                monster = snapshot.currentMonster,
            )

            // ── Battle area ──────────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
            ) {
                ForestBackground(Modifier.fillMaxSize())

                Row(Modifier.fillMaxSize()) {
                    HandCardsSide(
                        cards       = snapshot.ownedCards,
                        onPlaceCard = viewModel::placeCard,
                    )
                    BattleCenter(
                        monster        = snapshot.currentMonster,
                        fieldCardCount = snapshot.fieldCards.size,
                        modifier       = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                    )
                    HeroSlotsSide()
                }

                if (snapshot.tutorialStep != TutorialStep.COMPLETE) {
                    TutorialHint(
                        step     = snapshot.tutorialStep,
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(top = 8.dp, start = 76.dp, end = 60.dp),
                    )
                }
            }

            // ── Divider ──────────────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
            )

            // ── Summoning circle section ─────────────────────────────────────
            CircleSection(
                progress    = snapshot.circleProgress,
                cost        = snapshot.circleCost,
                taps        = snapshot.taps,
                circleLevel = snapshot.circleLevel,
                onTap       = viewModel::tapCircle,
                modifier    = Modifier.fillMaxWidth(),
            )
        }

        // ── Chest overlay ────────────────────────────────────────────────────
        snapshot.pendingChest?.let { chest ->
            ChestRevealOverlay(chest = chest, onOpen = viewModel::openChest)
        }
    }

    // ── Quit dialog ──────────────────────────────────────────────────────────
    if (showQuitDialog) {
        AlertDialog(
            onDismissRequest = { showQuitDialog = false; viewModel.resume() },
            title            = { Text(stringResource(R.string.dialog_quit_title)) },
            text             = { Text(stringResource(R.string.dialog_quit_message)) },
            confirmButton    = {
                TextButton(onClick = { showQuitDialog = false; onNavigateBack() }) {
                    Text(stringResource(R.string.common_yes))
                }
            },
            dismissButton    = {
                TextButton(onClick = { showQuitDialog = false; viewModel.resume() }) {
                    Text(stringResource(R.string.common_no))
                }
            },
        )
    }
}
