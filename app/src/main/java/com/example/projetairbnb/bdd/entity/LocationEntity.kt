package com.example.projetairbnb.bdd.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "locations")
data class LocationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    @ColumnInfo(name = "appartement_id")
    val apartmentId: Long,
    @ColumnInfo(name = "start_date")
    val startDate: Long,
    @ColumnInfo(name = "end_date")
    val endDate: Long,
    @ColumnInfo(name = "tenant_id")
    val tenantId: Int,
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
