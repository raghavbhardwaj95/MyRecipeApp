package com.example.myrecipeapp.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.ContentType.Application.Json
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

//It's function is to Make Internet Requests and also receive Responses
object KtorClient
{
    val client = HttpClient(Android)
    {
        //ContentNegotiation: used to convert data received from server to our model.
        install(ContentNegotiation)
        {
            json(
                Json
                {
                    // if there is any extra data coming from server
                    // simply ignore it and avoid app from crashing
                    ignoreUnknownKeys = true
                }
            )
        }
    }

    const val BASE_URL= "https://dummyjson.com/"
//    const val RECIPE="$BASE_URLrecipes"

}