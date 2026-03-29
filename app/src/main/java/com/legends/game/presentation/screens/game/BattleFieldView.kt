package com.legends.game.presentation.screens.game

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.legends.game.R
import com.legends.game.domain.model.CardRarity
import com.legends.game.domain.model.Monster
import com.legends.game.domain.model.MonsterType
import com.legends.game.domain.model.WeaponCard
import com.legends.game.domain.model.WeaponType

// ── Monster display ──────────────────────────────────────────────────────────

@Composable
fun MonsterView(monster: Monster, modifier: Modifier = Modifier) {
    val hpAnim by animateFloatAsState(
        targetValue   = monster.hpFraction,
        animationSpec = tween(300, easing = LinearEasing),
        label         = "monster_hp",
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text  = stringResource(monster.type.nameRes()),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text  = stringResource(
                R.string.monster_hp,
                monster.currentHp.toInt().coerceAtLeast(0),
                monster.maxHp.toInt()
            ),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        LinearProgressIndicator(
            progress   = { hpAnim },
            modifier   = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp)
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color      = Color(0xFFE53935),
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
        )
        Text(
            text  = stringResource(R.string.monster_drop, monster.tapDrop),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

// ── Cards on battlefield ─────────────────────────────────────────────────────

@Composable
fun FieldCardsRow(fieldCards: List<WeaponCard>, modifier: Modifier = Modifier) {
    if (fieldCards.isEmpty()) return
    LazyRow(
        modifier              = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(fieldCards, key = { it.id }) { card ->
            WeaponCardView(card = card, onClick = null)
        }
    }
}

// ── Cards in hand ─────────────────────────────────────────────────────────────

@Composable
fun HandCardsRow(
    ownedCards: List<WeaponCard>,
    onPlaceCard: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    if (ownedCards.isEmpty()) return
    Column(modifier = modifier) {
        Text(
            text     = stringResource(R.string.hand_label),
            style    = MaterialTheme.typography.labelMedium,
            color    = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 4.dp),
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(ownedCards, key = { it.id }) { card ->
                WeaponCardView(
                    card    = card,
                    onClick = { onPlaceCard(card.id) },
                    label   = stringResource(R.string.place_on_battlefield),
                )
            }
        }
    }
}

// ── Single weapon card ────────────────────────────────────────────────────────

@Composable
fun WeaponCardView(
    card: WeaponCard,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    label: String? = null,
) {
    val rarityColor = Color(card.rarity.colorHex)
    Column(
        modifier = modifier
            .size(width = 88.dp, height = 120.dp)
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surface)
            .border(2.dp, rarityColor, MaterialTheme.shapes.medium)
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
            .padding(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text      = stringResource(card.rarity.labelRes()),
            style     = MaterialTheme.typography.labelSmall,
            color     = rarityColor,
            textAlign = TextAlign.Center,
            maxLines  = 1,
        )
        Text(
            text      = stringResource(card.type.nameRes()),
            style     = MaterialTheme.typography.labelMedium,
            color     = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            maxLines  = 2,
            overflow  = TextOverflow.Ellipsis,
        )
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text  = stringResource(R.string.card_dps, card.damagePerSec),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (label != null) {
                Text(
                    text      = label,
                    style     = MaterialTheme.typography.labelSmall,
                    color     = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

// ── Resource mapping helpers ──────────────────────────────────────────────────

fun MonsterType.nameRes(): Int = when (this) {
    MonsterType.GOBLIN -> R.string.monster_goblin
    MonsterType.ORC    -> R.string.monster_orc
    MonsterType.TROLL  -> R.string.monster_troll
    MonsterType.DRAGON -> R.string.monster_dragon
}

fun WeaponType.nameRes(): Int = when (this) {
    WeaponType.SWORD  -> R.string.weapon_sword
    WeaponType.AXE    -> R.string.weapon_axe
    WeaponType.BOW    -> R.string.weapon_bow
    WeaponType.STAFF  -> R.string.weapon_staff
    WeaponType.DAGGER -> R.string.weapon_dagger
}

fun CardRarity.labelRes(): Int = when (this) {
    CardRarity.COMMON    -> R.string.rarity_common
    CardRarity.RARE      -> R.string.rarity_rare
    CardRarity.EPIC      -> R.string.rarity_epic
    CardRarity.LEGENDARY -> R.string.rarity_legendary
}
