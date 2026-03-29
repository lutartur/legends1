package com.legends.game.presentation.screens.game

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.legends.game.R
import com.legends.game.domain.model.ChestRarity
import com.legends.game.presentation.components.LegendButton

@Composable
fun ChestRevealOverlay(
    chest: ChestRarity,
    onOpen: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.7f)),
        contentAlignment = Alignment.Center,
    ) {
        AnimatedVisibility(
            visible = true,
            enter   = scaleIn(spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium)),
        ) {
            Column(
                modifier = Modifier
                    .padding(32.dp)
                    .background(
                        MaterialTheme.colorScheme.surface,
                        MaterialTheme.shapes.extraLarge,
                    )
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text  = chestEmoji(chest),
                    style = MaterialTheme.typography.displayLarge,
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text  = stringResource(chest.titleRes()),
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color(chest.color()),
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text      = stringResource(R.string.chest_tap_to_open),
                    style     = MaterialTheme.typography.bodyMedium,
                    color     = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )

                Spacer(Modifier.height(24.dp))

                LegendButton(
                    text    = stringResource(R.string.chest_open),
                    onClick = onOpen,
                )
            }
        }
    }
}

private fun chestEmoji(rarity: ChestRarity): String = when (rarity) {
    ChestRarity.COMMON    -> "📦"
    ChestRarity.RARE      -> "💎"
    ChestRarity.EPIC      -> "⚡"
    ChestRarity.LEGENDARY -> "🌟"
}

private fun ChestRarity.titleRes(): Int = when (this) {
    ChestRarity.COMMON    -> R.string.chest_common
    ChestRarity.RARE      -> R.string.chest_rare
    ChestRarity.EPIC      -> R.string.chest_epic
    ChestRarity.LEGENDARY -> R.string.chest_legendary
}

private fun ChestRarity.color(): Long = when (this) {
    ChestRarity.COMMON    -> 0xFF9E9E9E
    ChestRarity.RARE      -> 0xFF2196F3
    ChestRarity.EPIC      -> 0xFF9C27B0
    ChestRarity.LEGENDARY -> 0xFFFFB300
}
