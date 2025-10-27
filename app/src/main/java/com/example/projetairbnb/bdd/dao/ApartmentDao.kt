package com.example.projetairbnb.bdd.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.projetairbnb.bdd.entity.ApartmentEntity

@Dao
interface ApartmentDao {

    @Query("SELECT * FROM ApartmentEntity")
    fun getAll(): List<ApartmentEntity>

    @Query("SELECT * FROM ApartmentEntity WHERE id IN (:apartmentEntityIds)")
    fun loadAllByIds(apartmentEntityIds: IntArray): List<ApartmentEntity>

    @Query("SELECT * FROM ApartmentEntity WHERE title LIKE :title LIMIT 1")
    fun findByTitle(title: String): ApartmentEntity?

    @Insert
    fun insertAll(vararg apartments: ApartmentEntity)

    @Delete
    fun delete(apartment: ApartmentEntity)
}
