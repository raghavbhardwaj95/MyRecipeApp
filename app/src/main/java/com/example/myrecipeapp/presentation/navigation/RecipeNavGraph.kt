package com.example.myrecipeapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.myrecipeapp.presentation.screens.home.HomeScreen
import com.example.myrecipeapp.presentation.screens.recipeDetail.RecipeDetailScreen

@Composable
fun RecipeNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HomeRoute)
    {
        composable<Routes.HomeRoute>
        {
            HomeScreen({ id -> navController.navigate(Routes.RecipeDetailRoute(id)) })
        }

        composable<Routes.RecipeDetailRoute>
        {
            backStackEntry->
            val myData=backStackEntry.toRoute<Routes.RecipeDetailRoute>()
            RecipeDetailScreen(
                recipeId = myData.recipeId, onBack = {navController.popBackStack()}
            )
        }
    }
}