package com.example.projetairbnb.ui.components.bars

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.example.projetairbnb.bdd.entity.ApartmentEntity

@Composable
fun ApartmentBottomBar(apartment: ApartmentEntity) {
    Surface {

     Row(modifier = Modifier
         .fillMaxWidth()
         .padding(15.dp),
         horizontalArrangement = Arrangement.SpaceBetween,
         verticalAlignment = Alignment.CenterVertically){
         Text(text = "Total : ${apartment.price} €", modifier = Modifier.padding(start = 15.dp), fontWeight = FontWeight.Bold, color = Color.Black)
         Surface(modifier = Modifier.padding(end = 15.dp), color = Color.Blue, shape = RoundedCornerShape(10.dp)) {
                Text(text = "Book Now", modifier = Modifier.padding(10.dp), fontWeight = FontWeight.Bold, color = Color.White)
         }
     }
    }


}

 @Preview
@Composable
fun ApartmentBottomBarPreview() {
    val apartment = ApartmentEntity(
        id = 1,
        title = "Cozy Apartment",
        description = "A nice and cozy apartment in the city center.",
        price = 150.0f,
        rating = 4.5f,
        city = "Paris",
        address = "123 Main St",
        createdAt = 0,
        images = listOf()
    )
    ApartmentBottomBar(apartment)
 }