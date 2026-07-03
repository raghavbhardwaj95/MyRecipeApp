package com.example.myrecipeapp.data.remote.dto

import kotlinx.serialization.Serializable

//    Way to Change JSON VarName
//    @SerialName("name") val recipeName:String
@Serializable
data class RecipeDTO(
    val caloriesPerServing: Int,
    val cookTimeMinutes: Int,
    val cuisine: String,
    val difficulty: String,
    val id: Int,
    val image: String,
    val ingredients: List<String>,
    val instructions: List<String>,
    val mealType: List<String>,
    val name: String,
    val prepTimeMinutes: Int,
    val rating: Double,
    val reviewCount: Int,
    val servings: Int,
    val tags: List<String>,
    val userId: Int
)