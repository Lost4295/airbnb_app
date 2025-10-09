package com.example.projetairbnb.ui.viewModels

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.projetairbnb.bdd.entity.ApartmentEntity

import com.example.projetairbnb.repositories.ApartmentRepository

class ApartmentViewModel : ViewModel() {
    private val repository = ApartmentRepository()
    private val _apartments =
        mutableStateListOf<ApartmentEntity>().apply { addAll(repository.getAllApartments()) }
    val apartments = _apartments
    var iterator = 1


    fun addSampleApartment(
        title: String,
        price: Float,
        rating: Float = 0f,
        description: String,
        images: List<String>,
        address: String,
        city: String

    ) {
        val apartment: ApartmentEntity = ApartmentEntity(
            id = iterator,
            title = title,
            price = price,
            rating = rating,
            description = description,
            images = images,
            address = address,
            city = city
        )
        iterator++
        repository.addApartment(apartment)
        _apartments.add(apartment)
    }

    fun getApartmentById(id: Int): ApartmentEntity? {
        return _apartments.find { it.id == id }
    }

    fun deleteApartment(apartment: ApartmentEntity) {
        repository.deleteApartment(apartment)
        _apartments.removeAll { it.id == apartment.id }
    }

    fun updateApartment(updatedApartment: ApartmentEntity) {
        repository.updateApartment(updatedApartment)
        val index = _apartments.indexOfFirst { it.id == updatedApartment.id }
        if (index != -1) {
            _apartments[index] = updatedApartment
        }
    }

    fun filteredApartments(query: String): List<ApartmentEntity> {
        return if (query.isEmpty()) {
            apartments
        } else {
            apartments.filter {
                it.title.contains(query, ignoreCase = true) ||
                        it.description.contains(query, ignoreCase = true) ||
                        it.city.contains(query, ignoreCase = true)
            }
        }
    }

}