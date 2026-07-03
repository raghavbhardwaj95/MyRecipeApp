package com.example.myrecipeapp.presentation.screens.recipeDetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myrecipeapp.presentation.components.LoadingIndicator
import com.example.myrecipeapp.presentation.components.MyTopBar
import com.example.myrecipeapp.presentation.components.ErrorMessage
import com.example.myrecipeapp.presentation.viewModels.RecipeDetailViewModel
import com.example.myrecipeapp.ui.theme.myOrange

@Composable
fun RecipeDetailScreen(
    recipeId:Int,
    onBack:()-> Unit,
    viewModel: RecipeDetailViewModel = viewModel()

)
{
    LaunchedEffect(recipeId)
    {
        viewModel.fetchRecipeDetail(recipeId)
    }

    Scaffold(
        topBar = { MyTopBar(
            title = "Recipe Details",
            onBackClick  = onBack,
            icon = Icons.AutoMirrored.Filled.ArrowBack)
        }
    )
    {
        innerPadding->

        Box(Modifier.fillMaxSize()
            .background(myOrange.copy(0.02f))
            .padding(innerPadding))
        {
            when
            {
                viewModel.isLoading -> LoadingIndicator(3.dp)
                viewModel.errorMessage!=null -> ErrorMessage(errorMessage = viewModel.errorMessage,
                    onRetry = { viewModel.fetchRecipeDetail(recipeId) })
                viewModel.recipe!=null -> {
                    RecipeDetailContent(details = viewModel.recipe!!)
                }
            }
        }

    }

}