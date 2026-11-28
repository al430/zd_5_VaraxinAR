package com.example.pr5_varaxin.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.pr5_varaxin.ui.screens.DetailScreen
import com.example.pr5_varaxin.ui.screens.ListScreen

class NavGraph {

}

@Composable
fun AppNavHost(
    navController: NavHostController,
    isDark: Boolean,
    onToggleTheme: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") {
            ListScreen(navController, isDark, onToggleTheme)
        }
        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toInt() ?: 0
            DetailScreen(id, navController)
        }
    }
}
