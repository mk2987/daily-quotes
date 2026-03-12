package com.dailyquotes.app.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.dailyquotes.app.presentation.favorites.FavoritesScreen
import com.dailyquotes.app.presentation.history.HistoryScreen
import com.dailyquotes.app.presentation.home.HomeScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Favorites : Screen("favorites")
    object History : Screen("history")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    onShareQuote: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(onShareQuote = onShareQuote)
        }
        composable(Screen.Favorites.route) {
            FavoritesScreen()
        }
        composable(Screen.History.route) {
            HistoryScreen()
        }
    }
}
