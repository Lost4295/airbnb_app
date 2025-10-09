package com.example.projetairbnb.ui.components.bars

import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.projetairbnb.ui.components.elements.FilterButton

@Composable
fun FilterBar() {
    val items = listOf("Filters", "Price", "Type", "Rooms", "More")
    Surface(color = Color.Gray) {

        LazyRow{
            items(items.size) {
                for (item in items) {
                    FilterButton(text = item)
                }
            }
        }
    }
}

@Preview
@Composable
fun FilterBarPreview() {
    FilterBar()
}