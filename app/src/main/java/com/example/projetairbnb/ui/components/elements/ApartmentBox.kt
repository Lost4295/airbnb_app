package com.example.projetairbnb.ui.components.elements

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projetairbnb.bdd.entity.ApartmentEntity


@Composable
fun ApartmentBox(
    apartment: ApartmentEntity = ApartmentEntity(
        id = 0,
        title = "Title",
        description = "Description",
        price = 120.00f,
        rating = 4.98f,
        city = "City",
        address = "Address",
        images = emptyList()
    ),
    onClick: () -> Unit = {}
) {
    val context = LocalContext.current

    Surface(modifier = Modifier.padding(15.dp), onClick = onClick) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Surface(
                shape = RoundedCornerShape(5.dp),
                border = BorderStroke(1.dp, Color.Black),
                modifier = Modifier
                    .size(100.dp)
                    .padding(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    if (apartment.images.isNotEmpty()) {
                        val imageName = apartment.images.first()

                        val resId = remember(imageName) {
                            context.resources.getIdentifier( // Because its list of string (for later DB)
                                imageName,
                                "drawable",
                                context.packageName
                            )
                        }

                        if (resId != 0) {
                            Image(
                                painter = painterResource(id = resId),
                                contentDescription = apartment.title,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Text("Image")
                        }
                    } else {
                        Text("Image")
                    }
                }
            }

            Text(
                text = if (apartment.title.length > 20)
                    apartment.title.take(25) + "... - ${apartment.city}"
                else
                    "${apartment.title} - ${apartment.city}",
                modifier = Modifier.padding(5.dp)
            )

            Text(
                text = "120.00 €/night . ⭐ 4.98",
                modifier = Modifier.padding(5.dp)
            )
        }
    }
}


@Preview
@Composable
fun ApartmentBoxPreview() {
    ApartmentBox()
}