package com.example.tp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.tp.ui.MainScreen
import com.example.tp.ui.theme.ADDscreen

object Routes {
    const val MAIN = "main"
    const val ADD = "add"
}

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Routes.MAIN) {
        composable(Routes.MAIN) { MainScreen(navController) }
        composable(Routes.ADD) { ADDscreen(navController) }
    }
}


