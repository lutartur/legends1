package com.legends.game.presentation.screens.game

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.legends.game.R
import com.legends.game.domain.model.TutorialStep

@Composable
fun TutorialHint(
    step: TutorialStep,
    modifier: Modifier = Modifier,
) {
    val resId = step.hintRes() ?: return

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.95f),
                shape = MaterialTheme.shapes.medium,
            )
            .padding(horizontal = 16.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text      = stringResource(resId),
            style     = MaterialTheme.typography.bodyMedium,
            color     = MaterialTheme.colorScheme.onPrimaryContainer,
            textAlign = TextAlign.Center,
        )
    }
}

private fun TutorialStep.hintRes(): Int? = when (this) {
    TutorialStep.TAP_CIRCLE_10    -> R.string.tutorial_tap_circle_10
    TutorialStep.OPEN_FIRST_CHEST -> R.string.tutorial_open_chest
    TutorialStep.PLACE_FIRST_CARD -> R.string.tutorial_place_card
    TutorialStep.WATCH_BATTLE     -> R.string.tutorial_watch_battle
    TutorialStep.TAP_CIRCLE_25    -> R.string.tutorial_tap_circle_25
    TutorialStep.OPEN_SECOND_CHEST -> R.string.tutorial_open_chest
    TutorialStep.PLACE_SECOND_CARD -> R.string.tutorial_place_card
    TutorialStep.COMPLETE          -> null
}
