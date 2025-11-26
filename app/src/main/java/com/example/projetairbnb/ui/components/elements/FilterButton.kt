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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetairbnb.ui.theme.AirbnbDarkGray
import com.example.projetairbnb.ui.theme.AirbnbMediumGray
import com.example.projetairbnb.ui.theme.AirbnbWhite

@Composable
fun FilterButton(
    text: String = "Filters",
    isSelected: Boolean = false,
    onClick: () -> Unit = { }
) {
    Surface(
        modifier = Modifier
            .padding(horizontal = 4.dp, vertical = 8.dp)
            .height(36.dp),
        shape = RoundedCornerShape(20.dp),
        color = if (isSelected) AirbnbDarkGray else AirbnbWhite,
        border = BorderStroke(1.dp, if (isSelected) AirbnbDarkGray else AirbnbMediumGray),
        onClick = onClick
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = text,
                color = if (isSelected) AirbnbWhite else AirbnbDarkGray,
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