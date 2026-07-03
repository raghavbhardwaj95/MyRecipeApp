package com.example.myrecipeapp.presentation.screens.recipeDetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Egg
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.myrecipeapp.data.remote.dto.RecipeDTO
import com.example.myrecipeapp.ui.theme.myOrange

@Composable
fun RecipeDetailContent(details: RecipeDTO) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    )
    {
        AsyncImage(
            model = details.image,
            details.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(24.dp)),
            contentScale = ContentScale.Crop
        )

        DetailSection(title = "Recipe Details", icon = Icons.Default.RemoveRedEye)
        {
            Text(
                text = details.name,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Gray
            )

            Spacer(Modifier.height(4.dp))

            Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth())
            {
                InfoChip(details.cuisine, Icons.Default.Public)
                Spacer(Modifier.width(12.dp))
                InfoChip(details.difficulty, Icons.Default.Star)
                Spacer(Modifier.width(12.dp))
                InfoChip(details.mealType.firstOrNull() ?: "", Icons.Default.Bolt)
            }
        }

        DetailSection(title = "At a Glance", icon = Icons.Default.Timer)
        {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            )
            {
                StatItem("Prep", "${details.prepTimeMinutes}m", Icons.Default.Schedule)
                VerticalDivider(Modifier.height(50.dp), 1.dp, color = Color.LightGray)
                StatItem("Cook", "${details.cookTimeMinutes}", Icons.Default.Whatshot)
                VerticalDivider(Modifier.height(50.dp), 1.dp, color = Color.LightGray)
                StatItem("Serve", "${details.servings}", Icons.Default.Egg)
                VerticalDivider(Modifier.height(50.dp), 1.dp, color = Color.LightGray)
                StatItem("Cal", "${details.caloriesPerServing}", Icons.Default.LocalFireDepartment)
            }

        }

        DetailSection(title = "Ingredients", icon = Icons.Default.Restaurant)
        {
            details.ingredients.forEach { ingredient ->
                Row(Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.Top)
                {
                    Box(

                        modifier = Modifier
                            .padding(top = 7.dp)
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(color = myOrange)
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = ingredient,
                        color = Color.DarkGray.copy(alpha = 0.85f)
                    )


                }
            }
        }

        DetailSection(title = "Instructions", icon = Icons.Default.Info)
        {
            details.instructions.forEachIndexed { index, instruction ->
                Row(Modifier.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically,)
                {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .background(myOrange),
                        contentAlignment = Alignment.Center
                    )
                    {
                        Text("${index+1}", fontSize = 12.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    }

                    Spacer(Modifier.width(12.dp))

                    Text(

                        text = instruction,
                        color = Color.DarkGray.copy(alpha = 0.85f),
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}