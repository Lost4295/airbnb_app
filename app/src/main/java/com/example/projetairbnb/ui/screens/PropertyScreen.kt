package com.example.projetairbnb.ui.screens

import AppDatabase
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel

@Composable
fun PropertyScreen(id: Int = 0, viewModel: ApartmentViewModel, db: AppDatabase) {
    val apartment = viewModel.apartments.find { it.id == id }
    Surface {
        Column( modifier = Modifier.padding(15.dp)) {
            if (apartment != null) {
                Text(text = apartment.title)
                Text(text = apartment.description)
            } else {
                Text(text = "Apartment not found")
            }
        }
    }

}


@Preview
@Composable
fun PropertyScreenPreview() {
    PropertyScreen(2, ApartmentViewModel())
}


@Preview
@Composable
fun PropertyNotFoundScreenPreview() {
    PropertyScreen(-2, ApartmentViewModel())
}