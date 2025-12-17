package com.example.projetairbnb.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.ui.viewModels.ImageViewModel
import android.util.Log

@Composable
fun CreateAnnouncement (
    viewModel: ApartmentViewModel,
    navController: NavController,
    uid: String,
    imageViewModel: ImageViewModel
) {
    val colors = AirbnbTheme.colors
    val context = LocalContext.current

    var title by rememberSaveable { mutableStateOf("") }
    var rating by rememberSaveable { mutableFloatStateOf(0f) }
    var description by rememberSaveable { mutableStateOf("") }
    var address by rememberSaveable { mutableStateOf("") }
    var city by rememberSaveable { mutableStateOf("") }
    var price by rememberSaveable { mutableStateOf("") }

    Surface (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        color = colors.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "Créer une annonce",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Titre") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description")},
                singleLine = false,
                maxLines = 8,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                label = { Text("Adresse") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = city,
                onValueChange = { city = it },
                label = { Text("Ville") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = price,
                onValueChange = { newValue: String ->
                    val filteredValue = newValue.filter { it.isDigit() || it == ',' || it == '.' }

                    if (filteredValue.count { it == ',' } <= 1 && filteredValue.count { it == '.' } <= 1) {
                        price = filteredValue
                    }
                },
                label = { Text("Prix par nuit") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth(fraction = 0.5f)
                    .align(Alignment.CenterHorizontally),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            )

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    if (title.isBlank()) {
                        Toast.makeText(context, "Le titre est requis.", Toast.LENGTH_LONG).show()
                        return@Button
                    }

                    if (description.isBlank()) {
                        Toast.makeText(context, "La description est requise.", Toast.LENGTH_LONG).show()
                        return@Button
                    }

                    if (address.isBlank()) {
                        Toast.makeText(context, "L'adresse est requise.", Toast.LENGTH_LONG).show()
                        return@Button
                    }

                    if (city.isBlank()) {
                        Toast.makeText(context, "La ville est requise.", Toast.LENGTH_LONG).show()
                        return@Button
                    }

                    val priceNormalized = price.replace(',', '.')
                    val priceFloat = priceNormalized.toFloatOrNull()
                    if (priceFloat == null || priceFloat <= 0f) {
                        Toast.makeText(context, "Le prix doit être un nombre supérieur à 0.", Toast.LENGTH_LONG).show()
                        return@Button
                    }

                    val imagesList = imageViewModel.generateImages()
                    val now = System.currentTimeMillis()
                    Log.d("CreateAnnouncement", "Creating apartment with images: $imagesList")
                    val apartment = ApartmentEntity(
                        id = 0,
                        title = title,
                        rating = rating,
                        description = description,
                        createdAt = now,
                        address = address,
                        city = city,
                        price = priceFloat,
                        images = imagesList,
                        needsSync = true,
                        isDeleted = false,
                        lastModified = now,
                        host = uid
                    )

                    viewModel.addApartment(apartment)
                    Toast.makeText(context, "Annonce créée.", Toast.LENGTH_LONG).show()
                    navController.popBackStack()
                },
                modifier = Modifier
                    .fillMaxWidth(fraction = 0.7f)
                    .align(Alignment.CenterHorizontally),
                shape = RoundedCornerShape(12.dp)

            ) {
                Text(
                    text = "Créer",
                    fontSize = 22.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}