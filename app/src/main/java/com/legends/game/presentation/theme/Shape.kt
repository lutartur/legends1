package com.legends.game.presentation.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// Material 3 Expressive uses more rounded, "pill-forward" shapes
val LegendShapes = Shapes(
    // Small components — chips, text fields, small cards
    small        = RoundedCornerShape(8.dp),
    // Medium components — cards, dialogs, sheets
    medium       = RoundedCornerShape(16.dp),
    // Large components — bottom sheets, navigation drawers
    large        = RoundedCornerShape(24.dp),
    // Extra large — full-screen dialogs
    extraLarge   = RoundedCornerShape(32.dp)
)
