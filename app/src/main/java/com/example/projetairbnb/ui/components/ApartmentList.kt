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
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.ui.components.elements.ApartmentBox

@Composable
fun ApartmentList(
    title: String = "Title",
    apartments: List<ApartmentEntity> = listOf(),
    onCLick : (Int) -> Unit
){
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
            if (apartments.isNotEmpty()) {

                LazyRow {
                    items(apartments.size) {
                        apartments.forEach { elem ->
                            ApartmentBox(elem, onClick = { onCLick(elem.id) })
                        }
                    }
                }
            } else {
                Text(
                    text = "No apartments available",
                    color = Color.Gray,
                    modifier = Modifier.padding(15.dp)
                )
            }
        }


    }
}

@Preview
@Composable
fun ApartmentListEmptyPreview() {
    ApartmentList("Vide",onCLick = {_->})
}

@Preview
@Composable
fun ApartmentListPreview() {
    ApartmentList(title = "Liste", onCLick = {_->}, apartments = listOf(
        ApartmentEntity(
            id = 1,
            title = "Beautiful apartment in the city center",
            description = "A lovely apartment located in the heart of the city, close to all amenities.",
            price = 150.00f,
            rating = 4.85f,
            city = "Paris",
            address = "123 Main St, Paris",
            createdAt = 0,
            images = listOf()
        ),
        ApartmentEntity(
            id = 2,
            title = "Cozy studio near the beach",
            description = "A small but comfortable studio just a short walk from the beach.",
            price = 90.00f,
            rating = 4.50f,
            city = "Nice",
            address = "456 Beach Rd, Nice",
            createdAt = 0,
            images = listOf()
        ),
        ApartmentEntity(
            id = 3,
            title = "Spacious loft with a great view",
            description = "A modern loft with large windows offering stunning views of the city skyline.",
            price = 200.00f,
            rating = 4.95f,
            city = "Lyon",
            address = "789 Skyline Ave, Lyon",
            createdAt = 0,
            images = listOf()
        ))
    )
}

