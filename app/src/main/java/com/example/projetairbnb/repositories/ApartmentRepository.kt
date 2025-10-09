package com.example.projetairbnb.repositories

import androidx.compose.runtime.mutableStateListOf
import com.example.projetairbnb.models.Apartment

class ApartmentRepository {
    private val apartments: MutableList<Apartment> = mutableStateListOf(
        Apartment(
            1,
            "Cozy Apartment in Paris",
            description = "A lovely apartment in the heart of Paris.",
            price= 120.0f,
            rating = 0f,
            images = listOf("https://example.com/paris.jpg"),
            address = "some address",
            city= "Paris"
        ),
        Apartment(
            2,
            "Modern Loft in New York",
            description = "A stylish loft in downtown New York.",
            price= 200.0f,
            rating = 0f,
            images = listOf("https://example.com/ny.jpg"),
            address = "some address",
            city= "New York"
        ),
        Apartment(
            3,
            "Beach House in Miami",
            description = "A beautiful beach house with ocean views.",
            price= 250.0f,
            rating = 0f,
            images = listOf("https://example.com/miami.jpg"),
            address = "some address",
            city= "Miami"
        ),
        Apartment(
            4,
            "Mountain Cabin in Denver",
            description = "A cozy cabin in the mountains.",
            price= 150.0f,
            rating = 0f,
            images = listOf("https://example.com/denver.jpg"),
            address = "some address",
            city= "Denver"
        ),
        Apartment(
            5,
            "Luxury Villa in Los Angeles",
            description = "A luxurious villa with a private pool.",
            price= 300.0f,
            rating = 0f,
            images = listOf("https://example.com/la.jpg"),
            address = "some address",
            city= "Los Angeles"
        )

    )

    fun getAllApartments(): List<Apartment> = apartments.toList()

    fun getApartmentById(id: Int): Apartment? = apartments.find { it.id == id }

    fun addApartment(note: Apartment) = apartments.add(note)


    fun deleteApartment(note: Apartment) = apartments.removeAll { it.id == note.id }

    fun updateApartment(updatedApartment: Apartment) {
        val index = apartments.indexOfFirst { it.id == updatedApartment.id }
        if (index != -1) {
            apartments[index] = updatedApartment
        }
    }
}
