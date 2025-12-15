package com.example.projetairbnb.bdd.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "locations")
data class LocationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    @ColumnInfo(name = "appartement_id")
    @SerializedName("appartement_id")
    val apartmentId: Long,
    @ColumnInfo(name = "start_date")
    @SerializedName("start_date")
    val startDate: Long,
    @ColumnInfo(name = "end_date")
    @SerializedName("end_date")
    val endDate: Long,
    @ColumnInfo(name = "user_id")
    @SerializedName("user_id")
    val userId: String,
    @ColumnInfo(name = "created_at")
    @SerializedName("created_at")
    val createdAt: Long,
    @ColumnInfo(name = "updated_at")
    @SerializedName("updated_at")
    val updatedAt: Long,
    @ColumnInfo(name = "adults")
    @SerializedName("adults")
    val adults: Int,
    @ColumnInfo(name = "kids")
    @SerializedName("kids")
    val kids: Int,
    @ColumnInfo(name = "babies")
    @SerializedName("babies")
    val babies: Int,
    @ColumnInfo(name = "price")
    @SerializedName("price")
    val price: Float,
    @ColumnInfo(name = "host")
    @SerializedName("host")
    val host: String
)
