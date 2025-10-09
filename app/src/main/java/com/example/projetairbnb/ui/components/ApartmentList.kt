package com.example.projetairbnb.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projetairbnb.ui.components.elements.ApartmentBox

@Composable
fun ApartmentList(
    title: String = "Title",
) {

    val l = listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "10")
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(15.dp)
    ) {
        Column {
            Text(
                text = "$title >",
                color = Color.Blue,
                modifier = Modifier.padding(start = 15.dp, top = 15.dp)
            )
            LazyRow {
                items(l.size) {
                    l.forEach { elem ->
                        ApartmentBox(elem)
                    }
                }
            }
        }


    }
}

@Preview
@Composable
fun ApartmentListPreview() {
    ApartmentList()
}

