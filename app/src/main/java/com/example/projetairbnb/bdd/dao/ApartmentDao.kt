package com.example.projetairbnb.bdd.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.projetairbnb.bdd.entity.ApartmentEntity

@Dao
interface ApartmentDao {

    @Query("SELECT * FROM appartements")
    suspend fun getAll(): List<ApartmentEntity>

    @Query("SELECT * FROM appartements WHERE id = :id")
    suspend fun getById(id: Int): ApartmentEntity?

    @Insert
    suspend fun insert(vararg apartments: ApartmentEntity)

    @Update
    suspend fun update(apartment: ApartmentEntity)
    @Delete
    suspend fun delete(apartment: ApartmentEntity)
}
