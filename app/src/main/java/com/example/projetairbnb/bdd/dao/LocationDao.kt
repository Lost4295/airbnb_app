package com.example.projetairbnb.bdd.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.projetairbnb.bdd.entity.LocationEntity

@Dao
interface LocationDao {

    @Query("SELECT * FROM locations")
    suspend fun getAll(): List<LocationEntity>

    @Query("SELECT * FROM locations WHERE id = :id")
    suspend fun getById(id: Int): LocationEntity?

    @Query("SELECT * FROM locations WHERE appartement_id = :apartmentId")
    suspend fun getByApartmentId(apartmentId: Long): List<LocationEntity>

    @Query("SELECT * FROM locations WHERE user_id = :userId")
    suspend fun getByUserId(userId: String): List<LocationEntity>

    @Insert
    suspend fun insert(vararg reservations: LocationEntity)

    @Update
    suspend fun update(reservation: LocationEntity)

    @Delete
    suspend fun delete(reservation: LocationEntity)
}
