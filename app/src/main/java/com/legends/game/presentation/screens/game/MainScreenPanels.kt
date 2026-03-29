package com.legends.game.presentation.screens.game

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.legends.game.R
import com.legends.game.domain.model.Monster
import com.legends.game.domain.model.MonsterType
import com.legends.game.domain.model.WeaponCard

// ── Top bar ───────────────────────────────────────────────────────────────────

@Composable
fun LegendTopBar(
    taps: Long,
    xpFraction: Float,
    onEventsClick: () -> Unit,
    onPauseClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier        = modifier.fillMaxWidth(),
        color           = MaterialTheme.colorScheme.surface.copy(alpha = 0.97f),
        shadowElevation = 4.dp,
        tonalElevation  = 2.dp,
    ) {
        Row(
            modifier              = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment     = Alignment.CenterVertically,
        ) {
            // Player avatar
            Box(
                modifier         = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector        = Icons.Default.Person,
                    contentDescription = null,
                    tint               = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier           = Modifier.size(24.dp),
                )
            }

            Spacer(Modifier.width(8.dp))

            // Resource bars
            Column(
                modifier            = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                ResourceBar(
                    fraction = xpFraction.coerceIn(0f, 1f),
                    label    = stringResource(R.string.taps_label, taps),
                    color    = Color(0xFFFFB300),
                )
                ResourceBar(
                    fraction = 0f,
                    label    = "0 ◆",
                    color    = Color(0xFF26C6DA),
                )
            }

            Spacer(Modifier.width(6.dp))

            // Events button
            Box(
                modifier         = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(4.dp),
                    )
                    .clickable { onEventsClick() }
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text  = stringResource(R.string.events_label),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Spacer(Modifier.width(2.dp))

            // Pause button
            Box(
                modifier         = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .clickable { onPauseClick() },
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector        = Icons.Default.Pause,
                    contentDescription = stringResource(R.string.game_pause),
                    tint               = MaterialTheme.colorScheme.onSurface,
                    modifier           = Modifier.size(20.dp),
                )
            }
        }
    }
}

@Composable
private fun ResourceBar(
    fraction: Float,
    label: String,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier              = modifier.fillMaxWidth(),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        LinearProgressIndicator(
            progress   = { fraction },
            modifier   = Modifier
                .weight(1f)
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color      = color,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
        )
        Text(
            text     = label,
            style    = MaterialTheme.typography.labelSmall,
            color    = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
        )
    }
}

// ── Stage + Monster HP bar ────────────────────────────────────────────────────

@Composable
fun StageMonsterBar(
    stage: Int,
    wave: Int,
    monster: Monster?,
    modifier: Modifier = Modifier,
) {
    val hpAnim by animateFloatAsState(
        targetValue   = monster?.hpFraction ?: 0f,
        animationSpec = tween(300),
        label         = "stage_hp",
    )

    Row(
        modifier              = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))
            .padding(horizontal = 12.dp, vertical = 5.dp),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text  = stringResource(R.string.stage_label, stage, wave),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        LinearProgressIndicator(
            progress   = { hpAnim },
            modifier   = Modifier
                .weight(1f)
                .height(10.dp)
                .clip(RoundedCornerShape(5.dp)),
            color      = Color(0xFFEF5350),
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
        )

        if (monster != null) {
            Text(
                text  = stringResource(monster.type.nameRes()),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

// ── Forest background ─────────────────────────────────────────────────────────

@Composable
fun ForestBackground(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Sky
        drawRect(Color(0xFF0D1B2A))

        // Ground strip
        drawRect(
            color   = Color(0xFF1A3510),
            topLeft = Offset(0f, h * 0.60f),
            size    = Size(w, h * 0.40f),
        )

        // Trees: (centerX frac, baseY frac, height frac)
        listOf(
            Triple(0.12f, 0.60f, 0.42f),
            Triple(0.50f, 0.60f, 0.55f),
            Triple(0.82f, 0.60f, 0.38f),
        ).forEach { (xFrac, yFrac, hFrac) ->
            val cx    = w * xFrac
            val baseY = h * yFrac
            val tH    = h * hFrac
            val tW    = tH * 0.42f

            val outerPath = Path().apply {
                moveTo(cx, baseY - tH)
                lineTo(cx + tW, baseY)
                lineTo(cx - tW, baseY)
                close()
            }
            drawPath(outerPath, Color(0xFF1B3A10))

            val innerPath = Path().apply {
                moveTo(cx - tW * 0.08f, baseY - tH * 0.86f)
                lineTo(cx + tW * 0.58f, baseY)
                lineTo(cx - tW * 0.52f, baseY)
                close()
            }
            drawPath(innerPath, Color(0xFF2D5C22))
        }
    }
}

// ── Battle center (hero + monster) ───────────────────────────────────────────

@Composable
fun BattleCenter(
    monster: Monster?,
    fieldCardCount: Int,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier) {
        // Hero
        if (fieldCardCount > 0) {
            Column(
                modifier              = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 8.dp, bottom = 10.dp),
                horizontalAlignment   = Alignment.CenterHorizontally,
                verticalArrangement   = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text  = "⚔ $fieldCardCount",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFFFB300),
                )
                HeroFigure()
            }
        }

        // Monster
        monster?.let {
            MonsterFigure(
                monster  = it,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 8.dp, bottom = 10.dp),
            )
        }
    }
}

@Composable
private fun HeroFigure() {
    Box(
        modifier         = Modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(Color(0xFF388E3C).copy(alpha = 0.85f))
            .border(2.dp, Color(0xFF81C784), CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector        = Icons.Default.Person,
            contentDescription = null,
            tint               = Color.White,
            modifier           = Modifier.size(26.dp),
        )
    }
}

@Composable
private fun MonsterFigure(monster: Monster, modifier: Modifier = Modifier) {
    val color = when (monster.type) {
        MonsterType.GOBLIN -> Color(0xFF558B2F)
        MonsterType.ORC    -> Color(0xFF5D4037)
        MonsterType.TROLL  -> Color(0xFF37474F)
        MonsterType.DRAGON -> Color(0xFFC62828)
    }
    val size = when (monster.type) {
        MonsterType.GOBLIN -> 40.dp
        MonsterType.ORC    -> 50.dp
        MonsterType.TROLL  -> 58.dp
        MonsterType.DRAGON -> 66.dp
    }
    val shape = RoundedCornerShape(topStart = 36.dp, topEnd = 36.dp, bottomStart = 8.dp, bottomEnd = 8.dp)
    Box(
        modifier         = modifier
            .size(size)
            .clip(shape)
            .background(color.copy(alpha = 0.85f))
            .border(2.dp, color, shape),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text  = stringResource(monster.type.nameRes()).take(1),
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
        )
    }
}

// ── Hand cards (left sidebar) ─────────────────────────────────────────────────

@Composable
fun HandCardsSide(
    cards: List<WeaponCard>,
    onPlaceCard: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val padded: List<WeaponCard?> =
        cards.take(4) + List(maxOf(0, 4 - cards.size)) { null }

    Column(
        modifier            = modifier
            .width(72.dp)
            .fillMaxHeight()
            .padding(start = 4.dp, top = 8.dp, end = 2.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        padded.chunked(2).forEach { pair ->
            val a = pair[0]
            val b = pair[1]
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                CompactWeaponCard(card = a, onClick = a?.let { c -> { onPlaceCard(c.id) } })
                CompactWeaponCard(card = b, onClick = b?.let { c -> { onPlaceCard(c.id) } })
            }
        }
    }
}

@Composable
private fun CompactWeaponCard(card: WeaponCard?, onClick: (() -> Unit)?) {
    val shape = MaterialTheme.shapes.small
    if (card == null) {
        Box(
            modifier = Modifier
                .size(width = 30.dp, height = 44.dp)
                .clip(shape)
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f))
                .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), shape),
        )
    } else {
        val rarityColor = Color(card.rarity.colorHex)
        Column(
            modifier            = Modifier
                .size(width = 30.dp, height = 44.dp)
                .clip(shape)
                .background(MaterialTheme.colorScheme.surface)
                .border(1.5.dp, rarityColor, shape)
                .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
                .padding(2.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text      = stringResource(card.type.nameRes()).take(3),
                style     = MaterialTheme.typography.labelSmall,
                fontSize  = 7.sp,
                color     = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines  = 1,
            )
            Text(
                text      = "${card.damagePerSec.toInt()}",
                style     = MaterialTheme.typography.labelSmall,
                fontSize  = 7.sp,
                color     = rarityColor,
                textAlign = TextAlign.Center,
            )
        }
    }
}

// ── Hero slots (right sidebar) ────────────────────────────────────────────────

@Composable
fun HeroSlotsSide(modifier: Modifier = Modifier) {
    Column(
        modifier            = modifier
            .width(56.dp)
            .fillMaxHeight()
            .padding(end = 4.dp, top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        repeat(4) { HeroSlot() }
    }
}

@Composable
private fun HeroSlot() {
    Box(
        modifier         = Modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.25f))
            .border(1.5.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f), CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text  = "+",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
        )
    }
}

// ── Summoning circle section ──────────────────────────────────────────────────

@Composable
fun CircleSection(
    progress: Int,
    cost: Int,
    taps: Long,
    circleLevel: Int,
    onTap: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier            = modifier
            .background(MaterialTheme.colorScheme.background)
            .padding(top = 6.dp, bottom = 12.dp, start = 8.dp, end = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        // Luck bonus button
        Box(
            modifier         = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(Color(0xFFFFB300).copy(alpha = 0.10f))
                .border(1.5.dp, Color(0xFFFFB300).copy(alpha = 0.75f), CircleShape)
                .clickable { /* TODO: luck bonus */ },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text  = "✦",
                style = MaterialTheme.typography.labelLarge,
                color = Color(0xFFFFB300),
            )
        }

        // Resource nodes + summoning circle row
        Row(
            modifier              = Modifier.fillMaxWidth(),
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            ResourceNode(fraction = 0.35f, color = Color(0xFF8D6E63), symbol = "◉")
            SummoningCircle(
                progress = progress,
                cost     = cost,
                taps     = taps,
                onTap    = onTap,
                size     = 154.dp,
            )
            ResourceNode(fraction = 0.65f, color = Color(0xFF26C6DA), symbol = "◆")
        }

        // Chest progress bar
        Row(
            modifier              = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            LinearProgressIndicator(
                progress   = { if (cost > 0) progress.toFloat() / cost else 0f },
                modifier   = Modifier
                    .weight(1f)
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color      = MaterialTheme.colorScheme.tertiary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
            )
            Text(
                text  = "$progress/$cost",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Icon(
                imageVector        = Icons.Default.Star,
                contentDescription = null,
                tint               = Color(0xFFFFB300),
                modifier           = Modifier.size(18.dp),
            )
        }
    }
}

@Composable
private fun ResourceNode(
    fraction: Float,
    color: Color,
    symbol: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier         = modifier.size(52.dp),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(color.copy(alpha = 0.12f))
            drawArc(
                color      = color,
                startAngle = -90f,
                sweepAngle = fraction * 360f,
                useCenter  = false,
                style      = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round),
            )
        }
        Text(
            text  = symbol,
            style = MaterialTheme.typography.titleMedium,
            color = color,
        )
    }
}
