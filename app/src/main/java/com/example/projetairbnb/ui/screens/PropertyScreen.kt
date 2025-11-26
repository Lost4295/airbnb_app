package com.example.projetairbnb.ui.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import AppDatabase
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.ui.components.bars.ApartmentTopBar
import com.example.projetairbnb.ui.components.elements.ApartmentCarousel
import androidx.room.Database
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.R
import com.example.projetairbnb.ui.components.bars.ApartmentBottomBar

@Composable
fun PropertyScreen(id: Int = 0, viewModel: ApartmentViewModel, db: AppDatabase, onBackClick:()->Unit={}) {

    val apartment = viewModel.apartments.find { it.id == id }
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(15.dp)) {
            if (apartment != null) {
                ApartmentTopBar(
                    onBackClick = onBackClick,
                    showFavourite = true,
                    isFavorited = false
                )
                ApartmentCarousel(apartment = apartment)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {

                    Text(
                        text = apartment.title,
                        modifier = Modifier.padding(5.dp),
                        fontWeight = FontWeight.Bold,
                        fontSize = 35.sp
                    )
                }
                HorizontalDivider(thickness = 2.dp)


                Text(text = apartment.description)
                HorizontalDivider(thickness = 2.dp)

            } else {
                Text(text = "Apartment not found")
            }
        }
    }

}
