package com.example.myrecipeapp.data.remote

import com.example.myrecipeapp.data.remote.dto.AddRecipeRequest
import com.example.myrecipeapp.data.remote.dto.RecipeDTO
import com.example.myrecipeapp.data.remote.dto.RecipeResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

//it is a class that includes all API functions
// required to fetching/ adding/ updating/ deleting
// single/multiple data

class RecipeAPIService(private val client: HttpClient)
{
    suspend fun getAllRecipes(): RecipeResponse
    {
        return client.get(urlString = "${KtorClient.BASE_URL}recipes").body()
        // get=> to goto server
        // build => to convert received data into required format
    }

    suspend fun getRecipeById(id: Int): RecipeDTO
    {
        return client.get(urlString = "${KtorClient.BASE_URL}recipes/$id").body()
    }

    suspend fun addRecipe(request: AddRecipeRequest)
    {
        client.post(urlString = "${KtorClient.BASE_URL}recipes/add")
        {
            contentType(ContentType.Application.Json)
            // Now to kotlin class data =>> JSON (SERIALIZATION) : we use:setBody
            setBody(request)

        }
    }
}