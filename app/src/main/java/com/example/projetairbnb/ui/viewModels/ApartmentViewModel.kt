package com.example.projetairbnb.ui.viewModels

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetairbnb.bdd.dao.ApartmentDao
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ApartmentViewModel(private val dao: ApartmentDao) : ViewModel() {

    private val _apartments = mutableStateListOf<ApartmentEntity>()
    val apartments = _apartments

    // Hardcoded mock data for testing until database is ready
    private val mockApartments = listOf(
        ApartmentEntity(
            1,
            "Cozy Apartment in Paris",
            description = "A lovely apartment in the heart of Paris.",
            price = 120.0f,
            rating = 4.5f,
            images = listOf("https://example.com/paris.jpg"),
            address = "123 Rue de Rivoli",
            city = "Paris"
        ),
        ApartmentEntity(
            2,
            "Modern Loft in New York",
            description = "A stylish loft in downtown New York.",
            price = 200.0f,
            rating = 4.8f,
            images = listOf("https://example.com/ny.jpg"),
            address = "456 Broadway",
            city = "New York"
        ),
        ApartmentEntity(
            3,
            "Beach House in Miami",
            description = "A beautiful beach house with ocean views.",
            price = 250.0f,
            rating = 4.7f,
            images = listOf("https://example.com/miami.jpg"),
            address = "789 Ocean Drive",
            city = "Miami"
        ),
        ApartmentEntity(
            4,
            "Mountain Cabin in Denver",
            description = "A cozy cabin in the mountains.",
            price = 150.0f,
            rating = 4.6f,
            images = listOf("https://example.com/denver.jpg"),
            address = "321 Mountain Road",
            city = "Denver"
        ),
        ApartmentEntity(
            5,
            "Luxury Villa in Los Angeles",
            description = "A luxurious villa with a private pool.",
            price = 300.0f,
            rating = 4.9f,
            images = listOf("https://example.com/la.jpg"),
            address = "555 Sunset Blvd",
            city = "Los Angeles"
        ),
        ApartmentEntity(
            6,
            "Charming Studio in Paris",
            description = "A charming studio near the Eiffel Tower.",
            price = 95.0f,
            rating = 4.3f,
            images = listOf("https://example.com/paris2.jpg"),
            address = "10 Avenue de la Bourdonnais",
            city = "Paris"
        )
    )

    init {
        loadApartments()
    }

    private fun loadApartments() {
        viewModelScope.launch {
            val list = withContext(Dispatchers.IO) {
                dao.getAll()
            }
            // If database is empty, use mock data for testing
            if (list.isEmpty()) {
                _apartments.addAll(mockApartments)
            } else {
                _apartments.addAll(list)
            }
        }
    }

    fun addApartment(apartment: ApartmentEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.insertAll(apartment)
            _apartments.add(apartment)
        }
    }

    fun updateApartment(apartment: ApartmentEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.insertAll(apartment)
            val index = _apartments.indexOfFirst { it.id == apartment.id }
            if (index != -1) {
                _apartments[index] = apartment
            }
        }
    }

    fun deleteApartment(apartment: ApartmentEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.delete(apartment)
            _apartments.removeAll { it.id == apartment.id }
        }
    }

    fun getApartmentById(id: Int): ApartmentEntity? {
        return _apartments.find { it.id == id }
    }

    fun filteredApartments(query: String): List<ApartmentEntity> {
        return if (query.isEmpty()) apartments
        else apartments.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.description.contains(query, ignoreCase = true) ||
                    it.city.contains(query, ignoreCase = true)
        }
    }
}
