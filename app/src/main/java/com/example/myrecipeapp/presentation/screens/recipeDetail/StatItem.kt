package com.example.myrecipeapp.presentation.screens.recipeDetail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myrecipeapp.ui.theme.myOrange

@Composable
fun StatItem(label: String,value: String,icon: ImageVector)
{
    Column(horizontalAlignment = Alignment. CenterHorizontally)
    {
        Icon(
            imageVector = icon,
            contentDescription = null, tint = myOrange, modifier = Modifier.size(24.dp)
        )
        Spacer(Modifier.height(4.dp))
        Text(value, fontSize = 16.sp, fontWeight = FontWeight.Bold,color=Color.Black )
        Text(label, fontSize = 12.sp,color=Color.Gray )
    }
}