package com.example.myrecipeapp.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MenuOpen
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myrecipeapp.presentation.components.ErrorMessage
import com.example.myrecipeapp.presentation.components.LoadingIndicator
import com.example.myrecipeapp.presentation.viewModels.HomeViewModel
import com.example.myrecipeapp.ui.theme.myOrange

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onRecipeClick:(Int)->Unit,
    viewModel: HomeViewModel= viewModel()
)
{
    Scaffold(
        topBar = {
            TopAppBar(
                title = {Text("Recipes",
                    fontWeight = FontWeight.Bold,
                    color = Color.Red )
                }, colors = TopAppBarDefaults.topAppBarColors(myOrange.copy(0.05f))
            )
        }
    )
    {
        innerPadding->
        Box(Modifier
            .fillMaxSize()
            .background(myOrange.copy(0.02f))
            .padding(innerPadding))
        {
            when
            {
                viewModel.isLoading -> LoadingIndicator(3.dp)
                viewModel.errorMessage!=null -> ErrorMessage(errorMessage = viewModel.errorMessage
                , onRetry = { viewModel.fetchRecipes() })
                else->
                    {
                        LazyVerticalGrid(GridCells.Fixed(2),
                            contentPadding = PaddingValues(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp))
                        {
                            item(span = { GridItemSpan(maxLineSpan) } ) // With This We are passing this item max width.
                            {
                                HomeHeader()
                            }
                            if(viewModel.Categories.size> 1)
                            {
                                item(span = { GridItemSpan(maxLineSpan) } )
                                {
                                    CategorySection(viewModel.Categories,
                                        viewModel.selectedCategory,
                                        viewModel::onCategorySelected)

                                }
                            }

                                item(span = { GridItemSpan(maxLineSpan) } )
                                {
                                    SectionHeader(
                                        title = if (viewModel.selectedCategory == "All") "All Recipes" else viewModel. selectedCategory,
                                        icon = Icons.Default.MenuOpen

                                    )
                                }

                                if(viewModel.recipes.isEmpty())
                                {
                                    item(span = { GridItemSpan(maxLineSpan) } )
                                    {
                                        Box(Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 48.dp),
                                            contentAlignment = Alignment.Center)
                                        {
                                            Text("No Recipes found :( ", color = Color.Red,
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Bold)

                                        }
                                    }

                                }
                                else
                                {
                                    items(viewModel.recipes, key = {it.id})
                                    {
                                        recipe->
                                            RecipeCard(
                                                recipe = recipe,
                                                onClick = { onRecipeClick(recipe.id) } )
                                    }
                                }

                        }
                    }
            }

        }
    }

}