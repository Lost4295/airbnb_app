package com.example.projetairbnb.bdd.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.projetairbnb.bdd.entity.ApartmentEntity

@Dao
interface ApartmentDao {

    // Récupérer tous les appartements non supprimés
    @Query("SELECT * FROM appartements WHERE isDeleted = 0")
    suspend fun getAll(): List<ApartmentEntity>

    // Récupérer un appartement par son ID
    @Query("SELECT * FROM appartements WHERE id = :id")
    suspend fun getById(id: Long): ApartmentEntity?

    // Récupérer les appartements en attente de synchronisation
    @Query("SELECT * FROM appartements WHERE needsSync = 1")
    suspend fun getPendingSync(): List<ApartmentEntity>

    // Insérer un appartement et retourner son ID
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(apartment: ApartmentEntity): Long

    // Insérer plusieurs appartements
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(apartments: List<ApartmentEntity>)

    // Mettre à jour un appartement
    @Update
    suspend fun update(apartment: ApartmentEntity)

    // Supprimer un appartement
    @Delete
    suspend fun delete(apartment: ApartmentEntity)

    // Supprimer tous les appartements (pour le refresh depuis l'API)
    @Query("DELETE FROM appartements")
    suspend fun deleteAll()
}