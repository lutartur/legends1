package com.legends.game.domain.model

enum class TutorialStep {
    TAP_CIRCLE_10,    // Tap circle 10 times to get first chest
    OPEN_FIRST_CHEST, // Open the pending chest
    PLACE_FIRST_CARD, // Place the card on the battlefield
    WATCH_BATTLE,     // Watch auto-battle — triggers when first monster spawns
    TAP_CIRCLE_25,    // Tap 25 more times for second chest
    OPEN_SECOND_CHEST,
    PLACE_SECOND_CARD,
    COMPLETE,         // Free play
}
