package com.example.myrecipeapp.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import com.example.myrecipeapp.presentation.viewModels.RecipeDetailViewModel
import com.example.myrecipeapp.ui.theme.myOrange

@Composable
fun ErrorMessage(errorMessage:String?,onRetry:()->Unit)
{
    Column(
        Modifier
        .fillMaxSize()
        .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    )
    {
        Text(errorMessage?: "",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Red,
            textAlign = TextAlign.Center)

        Spacer(Modifier.height(24.dp))

        Button(onRetry,
            Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(myOrange,Color.White))
        {
            Text("Retry :(",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold)
        }
    }

}