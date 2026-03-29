package com.legends.game.presentation.screens.game

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.legends.game.R

@Composable
fun SummoningCircle(
    progress: Int,
    cost: Int,
    taps: Long,
    onTap: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 160.dp,
) {
    val fraction = if (cost > 0) (progress.toFloat() / cost).coerceIn(0f, 1f) else 0f
    val disabled = taps <= 0L

    var tapped by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (tapped) 0.92f else 1f,
        animationSpec = spring(dampingRatio = 0.4f, stiffness = 600f),
        finishedListener = { tapped = false },
        label = "circle_scale",
    )
    val arcSweep by animateFloatAsState(
        targetValue = fraction * 360f,
        animationSpec = tween(200, easing = FastOutSlowInEasing),
        label = "arc_sweep",
    )

    val primaryColor  = MaterialTheme.colorScheme.primary
    val surfaceColor  = MaterialTheme.colorScheme.surfaceVariant
    val disabledColor = MaterialTheme.colorScheme.outline

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(size)
                .graphicsLayer { scaleX = scale; scaleY = scale }
                .pointerInput(disabled) {
                    detectTapGestures {
                        if (!disabled) {
                            tapped = true
                            onTap()
                        }
                    }
                },
        ) {
            Canvas(modifier = Modifier.size(size)) {
                val strokeWidth = 12.dp.toPx()
                val radius = this.size.minDimension / 2f - strokeWidth
                val topLeft = Offset(strokeWidth, strokeWidth)
                val arcSize = Size(radius * 2, radius * 2)

                // Background track
                drawArc(
                    color     = surfaceColor,
                    startAngle = -90f,
                    sweepAngle = 360f,
                    useCenter  = false,
                    topLeft    = topLeft,
                    size       = arcSize,
                    style      = Stroke(width = strokeWidth, cap = StrokeCap.Round),
                )

                // Progress arc
                if (arcSweep > 0f) {
                    drawArc(
                        brush = Brush.sweepGradient(
                            colors = listOf(primaryColor, primaryColor.copy(alpha = 0.6f), primaryColor),
                        ),
                        startAngle = -90f,
                        sweepAngle = arcSweep,
                        useCenter  = false,
                        topLeft    = topLeft,
                        size       = arcSize,
                        style      = Stroke(width = strokeWidth, cap = StrokeCap.Round),
                    )
                }

                // Centre glow when nearly full
                if (fraction > 0.7f) {
                    drawCircle(
                        color  = primaryColor.copy(alpha = (fraction - 0.7f) * 0.5f),
                        radius = radius * 0.6f,
                        center = this.center,
                    )
                }

                // Centre fill
                drawCircle(
                    color  = if (disabled) disabledColor.copy(alpha = 0.3f)
                             else surfaceColor.copy(alpha = 0.8f),
                    radius = radius - strokeWidth / 2,
                    center = this.center,
                )
            }

            // Progress label inside circle
            Text(
                text  = "$progress / $cost",
                style = MaterialTheme.typography.titleMedium,
                color = if (disabled) MaterialTheme.colorScheme.outline
                        else MaterialTheme.colorScheme.onSurface,
            )
        }

        Spacer(Modifier.height(6.dp))

        Text(
            text  = stringResource(R.string.circle_taps_available, taps),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
