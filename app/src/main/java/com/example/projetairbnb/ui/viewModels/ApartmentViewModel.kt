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

    init {
        loadApartments()
    }

    private fun loadApartments() {
        viewModelScope.launch {
            val list = withContext(Dispatchers.IO) {
                dao.getAll()
            }
            _apartments.addAll(list)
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
