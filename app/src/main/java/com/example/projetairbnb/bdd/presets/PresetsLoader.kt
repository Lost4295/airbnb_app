package com.example.projetairbnb.bdd.presets

import com.example.projetairbnb.bdd.dao.ApartmentDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object PresetsLoader {

    suspend fun loadApartments(dao: ApartmentDao) {
        withContext(Dispatchers.IO) {
            presetApartments.forEach {
                dao.insertAll(it)
            }
        }
    }
}