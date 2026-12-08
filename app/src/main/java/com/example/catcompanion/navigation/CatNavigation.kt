package com.example.catcompanion.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.catcompanion.ui.screens.CatDetailScreen
import com.example.catcompanion.ui.screens.HomeScreen
import com.example.catcompanion.viewmodel.CatViewModel
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.ui.Modifier

@Composable
fun CatNavigation() {
    val navController = rememberNavController()
    val catViewModel: CatViewModel = viewModel()

    val cats by catViewModel.cats.collectAsState()

    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = Modifier.safeDrawingPadding()
    ) {
        composable("home") {
            HomeScreen(
                cats = cats,
                onCatClick = { catId ->
                    navController.navigate("cat/$catId")
                }
            )
        }

        composable(
            route = "cat/{catId}",
            arguments = listOf(
                navArgument("catId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val catId = backStackEntry.arguments?.getInt("catId")
            val selectedCat = cats.firstOrNull { it.id == catId }

            CatDetailScreen(
                cat = selectedCat,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
