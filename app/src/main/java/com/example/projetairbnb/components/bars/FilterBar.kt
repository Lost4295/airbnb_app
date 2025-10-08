package com.example.projetairbnb.components.bars

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.projetairbnb.components.elements.FilterButton

@Composable
fun FilterBar(){
    val scrollState = rememberScrollState()
    val items = listOf("Filters", "Price", "Type", "Rooms", "More")
    Row (modifier = Modifier.horizontalScroll(scrollState)) {
        for (item in items) {
            FilterButton(text = item)
        }
    }
}

@Preview
@Composable
fun FilterBarPreview() {
    FilterBar()
}