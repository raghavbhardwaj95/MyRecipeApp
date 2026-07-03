package com.example.myrecipeapp.presentation.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myrecipeapp.data.Repository.RecipeRepositoryImplementation
import com.example.myrecipeapp.data.remote.KtorClient
import com.example.myrecipeapp.data.remote.RecipeAPIService
import com.example.myrecipeapp.data.remote.dto.RecipeDTO
import com.example.myrecipeapp.domain.repository.RecipeRepository
import kotlinx.coroutines.launch

class HomeViewModel: ViewModel()
{
    private val myRepository: RecipeRepository =
        RecipeRepositoryImplementation(RecipeAPIService(KtorClient.client))

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var recipes by mutableStateOf<List<RecipeDTO>>(emptyList())
        private set

    var Categories by mutableStateOf<List<String>>(listOf("All"))
        private set

    var selectedCategory by mutableStateOf("All")
        private set

    private var myAllRecipes:List<RecipeDTO> = emptyList()

    init {
        fetchRecipes()
    }

    fun fetchRecipes()
    {
        isLoading=true
        errorMessage=null
        //Suspend functions can't be called directly
        //Must be called within Coroutine Scope.

        //we ll use viewModel Scope over coroutine scope cause its dependency is added
        viewModelScope.launch {
            try
            {
                val result= myRepository.getAllRecipes()
                myAllRecipes=result

                val cuisines= result.map { it.cuisine }.distinct().sorted()
                Categories = listOf("All") + cuisines

                applyFilters()

            }

            catch (e: Exception)
            {
                errorMessage=e.message?:"Unexpected Error Occurred :("
            }

            finally
            {
                isLoading=false
            }
        }
    }

    fun onCategorySelected(category: String)
    {
        selectedCategory = category
        applyFilters()
    }

    private fun applyFilters()
    {
        recipes=
            if (selectedCategory == "All") myAllRecipes
            else myAllRecipes.filter { it.cuisine == selectedCategory }
    }
}