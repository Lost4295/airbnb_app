package com.example.projetairbnb.repositories

import androidx.compose.runtime.mutableStateListOf
import com.example.projetairbnb.bdd.entity.ApartmentEntity

class ApartmentRepository {
    private val apartments: MutableList<ApartmentEntity> = mutableStateListOf(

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
