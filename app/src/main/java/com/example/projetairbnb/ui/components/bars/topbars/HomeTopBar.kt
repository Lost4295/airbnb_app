package com.example.projetairbnb.ui.components.bars.topbars

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.projetairbnb.ui.theme.AirbnbTheme

@Composable
fun HomeTopBar(searchQuery:String, onQueryChange: (elem:String) ->Unit) {
    val colors = AirbnbTheme.colors

    Column(
        modifier = Modifier.background(colors.surface)
    ) {
        SearchBar(
            query = searchQuery,
            onQueryChange = onQueryChange
        )
        //FilterBar()
    }
}