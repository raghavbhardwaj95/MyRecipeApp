package com.example.myrecipeapp.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes
{
    @Serializable
    object HomeRoute{}

    @Serializable
    data class RecipeDetailRoute(val recipeId:Int)
}