package com.example.myrecipeapp.presentation.screens.recipeDetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myrecipeapp.ui.theme.myOrange

@Composable
fun InfoChip(label: String, icon: ImageVector) {
    if (label.isBlank()) return

    Row(
        Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(myOrange.copy(0.1f))
            .padding(12.dp, 6.dp), verticalAlignment = Alignment.CenterVertically
    )
    {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = myOrange,
            modifier = Modifier.size(14.dp)
        )

        Spacer(Modifier.width(4.dp))

        Text(label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = myOrange)
    }

}