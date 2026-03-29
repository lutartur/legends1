package com.legends.game.presentation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.legends.game.presentation.screens.menu.MenuScreen
import com.legends.game.presentation.theme.LegendTheme
import org.junit.Rule
import org.junit.Test

class MenuScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun playButtonIsVisible() {
        composeRule.setContent {
            LegendTheme {
                MenuScreen(
                    onPlay        = {},
                    onSettings    = {},
                    onLeaderboard = {},
                )
            }
        }
        // TODO: verify UI elements without Hilt — use a fake ViewModel
    }
}
