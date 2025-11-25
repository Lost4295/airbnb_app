package com.example.projetairbnb.bdd.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ApartmentEntity")
data class ApartmentEntity(
    @PrimaryKey val id: Int,
    @ColumnInfo(name = "title") val title: String,
    @ColumnInfo(name = "price") val price: Float,
    @ColumnInfo(name = "rating") val rating: Float = 0f,
    @ColumnInfo(name = "description") val description: String,
    @ColumnInfo(name = "images") val images: List<String>,
    @ColumnInfo(name = "address") val address: String,
    @ColumnInfo(name = "city") val city: String,
    )