package com.example.projetairbnb.bdd.presets

import androidx.room.TypeConverter

class Converters {

    @TypeConverter
    fun fromString(value: String): List<String> {
        return value.split(",")   // ou tu peux utiliser JSON pour plus de robustesse
    }

    @TypeConverter
    fun listToString(list: List<String>): String {
        return list.joinToString(",")
    }

}