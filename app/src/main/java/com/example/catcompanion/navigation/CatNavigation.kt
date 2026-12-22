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
import com.example.catcompanion.ui.screens.CatFormScreen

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
                },
                onAddCatClick = {
                    navController.navigate("add_cat")
                }
            )
        }

        composable("add_cat") {
            CatFormScreen(
                onSave = { cat ->
                    catViewModel.addCat(cat)
                    navController.popBackStack()
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = "edit_cat/{catId}",
            arguments = listOf(navArgument("catId") { type = NavType.IntType })
        ) { backStackEntry ->
            val catId = backStackEntry.arguments?.getInt("catId")
            val selectedCat = cats.firstOrNull { it.id == catId }

            if (selectedCat != null) {
                CatFormScreen(
                    cat = selectedCat,
                    onSave = { updatedCat ->
                        catViewModel.updateCat(updatedCat)
                        navController.popBackStack()
                    },
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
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
                onBackClick = { navController.popBackStack() },
                onEditClick = { catId ->
                    navController.navigate("edit_cat/$catId")
                }
            )
        }
    }
}
