package com.example.projetairbnb.repositories

import androidx.compose.runtime.mutableStateListOf
import com.example.projetairbnb.bdd.entity.ApartmentEntity

//A NE PAS UTILISER  a remplacer par Apartement ENtity Partout

class ApartmentRepository {
    private val apartments: MutableList<ApartmentEntity> = mutableStateListOf(
        ApartmentEntity(
            1,
            "Cozy Apartment in Paris",
            description = "A lovely apartment in the heart of Paris.",
            price = 120.0f,
            rating = 0f,
            images = listOf("https://example.com/paris.jpg"),
            address = "some address",
            createdAt = 0,
            city = "Paris"
        ),
        ApartmentEntity(
            2,
            "Modern Loft in New York",
            description = "A stylish loft in downtown New York.",
            price = 200.0f,
            rating = 0f,
            images = listOf("https://example.com/ny.jpg"),
            address = "some address",
            createdAt = 0,
            city = "New York"
        ),
        ApartmentEntity(
            3,
            "Beach House in Miami",
            description = "A beautiful beach house with ocean views.",
            price = 250.0f,
            rating = 0f,
            images = listOf("https://example.com/miami.jpg"),
            address = "some address",
            createdAt = 0,
            city = "Miami"

        ),
        ApartmentEntity(
            4,
            "Mountain Cabin in Denver",
            description = "A cozy cabin in the mountains.",
            price = 150.0f,
            rating = 0f,
            images = listOf("https://example.com/denver.jpg"),
            address = "some address",
            createdAt = 0,
            city = "Denver"
        ),
        ApartmentEntity(
            5,
            "Luxury Villa in Los Angeles",
            description = "A luxurious villa with a private pool.",
            price = 300.0f,
            rating = 0f,
            images = listOf("https://example.com/la.jpg"),
            address = "some address",
            createdAt = 0,
            city = "Los Angeles"
        )

    )
    fun getAllApartments(): List<ApartmentEntity> = apartments.toList()

    fun getApartmentById(id: Int): ApartmentEntity? = apartments.find { it.id == id }

    fun addApartment(note: ApartmentEntity) = apartments.add(note)


    fun deleteApartment(note: ApartmentEntity) = apartments.removeAll { it.id == note.id }

    fun updateApartment(updatedApartment: ApartmentEntity) {
        val index = apartments.indexOfFirst { it.id == updatedApartment.id }
        if (index != -1) {
            apartments[index] = updatedApartment
        }
    }
}
