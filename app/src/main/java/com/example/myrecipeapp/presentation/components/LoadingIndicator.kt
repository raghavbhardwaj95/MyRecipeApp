package com.example.myrecipeapp.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.example.myrecipeapp.ui.theme.myOrange

@Composable
fun LoadingIndicator(strokeWidth: Dp)
{
    Box(Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center)
    {
        CircularProgressIndicator(color = myOrange, strokeWidth = strokeWidth)
    }
}