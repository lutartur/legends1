package com.legends.game.presentation.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.legends.game.presentation.screens.game.GameScreen
import com.legends.game.presentation.screens.leaderboard.LeaderboardScreen
import com.legends.game.presentation.screens.menu.MenuScreen
import com.legends.game.presentation.screens.settings.SettingsScreen

@Composable
fun LegendNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController   = navController,
        startDestination = RouteMenu,
        // Default transitions — Expressive motion: scale + fade for non-hierarchical,
        // slide for hierarchical navigation
        enterTransition  = { scaleIn(initialScale = 0.9f) + fadeIn() },
        exitTransition   = { scaleOut(targetScale = 1.1f) + fadeOut() },
        popEnterTransition  = { scaleIn(initialScale = 1.1f) + fadeIn() },
        popExitTransition   = { scaleOut(targetScale = 0.9f) + fadeOut() }
    ) {
        composable<RouteMenu> {
            MenuScreen(
                onPlay        = { navController.navigate(RouteGame) },
                onSettings    = { navController.navigate(RouteSettings) },
                onLeaderboard = { navController.navigate(RouteLeaderboard) },
            )
        }

        composable<RouteGame>(
            enterTransition = { fadeIn() },
            exitTransition  = { fadeOut() }
        ) {
            GameScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<RouteSettings>(
            enterTransition = { slideInHorizontally { it } },
            popExitTransition = { slideOutHorizontally { it } }
        ) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<RouteLeaderboard>(
            enterTransition = { slideInHorizontally { it } },
            popExitTransition = { slideOutHorizontally { it } }
        ) {
            LeaderboardScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
