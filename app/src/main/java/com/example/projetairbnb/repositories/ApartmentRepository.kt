package com.example.projetairbnb.repositories

import androidx.compose.runtime.mutableStateListOf
import com.example.projetairbnb.models.Apartment

class ApartmentRepository {
    private val apartments: MutableList<Apartment> = mutableStateListOf(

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
