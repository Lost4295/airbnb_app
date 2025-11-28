package com.example.projetairbnb.bdd.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "locations")
data class LocationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    @ColumnInfo(name = "date_debut")
    val dateDebut: Long,
    @ColumnInfo(name = "date_fin")
    val dateFin: Long,
    @ColumnInfo(name = "locataireId")
    val locataireId: Int,
    @ColumnInfo(name = "created_at")
    val createdAt: Long,
    @ColumnInfo(name = "updated_at")
    val updatedAt: Long,
    @ColumnInfo(name = "adults")
    val adults: Int,
    @ColumnInfo(name = "kids")
    val kids: Int,
    @ColumnInfo(name = "babies")
    val babies: Int,
    @ColumnInfo(name = "price")
    val price: Float
)
