package com.tuescuela.meditationtracker.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tuescuela.meditationtracker.ui.screens.AddSessionScreen
import com.tuescuela.meditationtracker.ui.screens.HomeScreen
import com.tuescuela.meditationtracker.ui.viewmodel.MeditationViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object AddSession : Screen("add_session")
}

@Composable
fun NavigationGraph(
    navController: NavHostController = rememberNavController(),
    viewModel: MeditationViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        // Pantalla principal
        composable(route = Screen.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                onAddSessionClick = {
                    navController.navigate(Screen.AddSession.route)
                }
            )
        }

        // Pantalla de agregar sesión
        composable(route = Screen.AddSession.route) {
            AddSessionScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}