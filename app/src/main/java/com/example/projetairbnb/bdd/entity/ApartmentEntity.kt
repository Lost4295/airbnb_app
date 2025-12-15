package com.example.projetairbnb.bdd.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.projetairbnb.bdd.Converters

@Entity(tableName = "appartements")
data class ApartmentEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "rating")
    val rating: Float,
    @ColumnInfo(name = "description")
    val description: String,
    @ColumnInfo(name = "created_at")
    val createdAt: Long,
    @ColumnInfo(name = "address")
    val address: String,
    @ColumnInfo(name = "city")
    val city: String,
    @ColumnInfo(name = "host")
    val host: String,
    @ColumnInfo(name = "price")
    val price: Float,
    @ColumnInfo(name = "images")
    @TypeConverters(Converters::class)
    val images: List<String>,

    // Champs pour la synchronisation
    @ColumnInfo(name = "needsSync")
    val needsSync: Boolean = false,  // Indique si des changements doivent être synchronisés
    @ColumnInfo(name = "isDeleted")
    val isDeleted: Boolean = false,  // Indique si l'élément est supprimé localement
    @ColumnInfo(name = "lastModified")
    val lastModified: Long = System.currentTimeMillis() // Timestamp de dernière modification
)
