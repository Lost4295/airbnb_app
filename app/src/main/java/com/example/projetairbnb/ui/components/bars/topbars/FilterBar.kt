package com.example.projetairbnb.ui.components.bars.topbars

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projetairbnb.ui.components.elements.FilterButton
import com.example.projetairbnb.ui.theme.AirbnbTheme

@Composable
fun FilterBar() {
    val items = listOf("Filters", "Price", "Type", "Rooms", "More")
    val colors = AirbnbTheme.colors

    Surface(color = colors.surface) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(items) { item ->
                FilterButton(text = item)
            }
        }
    }
}

@Preview
@Composable
fun FilterBarPreview() {
    FilterBar()
}