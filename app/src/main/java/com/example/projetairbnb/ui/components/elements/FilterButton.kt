package com.example.projetairbnb.ui.components.elements

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetairbnb.ui.theme.AirbnbTheme

@Composable
fun FilterButton(
    text: String = "Filters",
    isSelected: Boolean = false,
    onClick: () -> Unit = { }
) {
    val colors = AirbnbTheme.colors

    Surface(
        modifier = Modifier
            .padding(horizontal = 4.dp, vertical = 8.dp)
            .height(36.dp),
        shape = RoundedCornerShape(20.dp),
        color = if (isSelected) colors.textPrimary else colors.card,
        border = BorderStroke(1.dp, if (isSelected) colors.textPrimary else colors.textSecondary),
        onClick = onClick
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = text,
                color = if (isSelected) colors.card else colors.textPrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Preview
@Composable
fun FilterButtonPreview() {
    Row {
        FilterButton(text = "Filters")
        FilterButton(text = "Selected", isSelected = true)
    }
}