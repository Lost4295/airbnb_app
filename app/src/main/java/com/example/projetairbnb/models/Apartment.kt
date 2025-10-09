package com.example.projetairbnb.models

data class Apartment(
    val id:Int,
    val title: String,
    val price:Float,
    val rating:Float,
    val description: String,
    val images:List<String>,
    val address:String,
    val city:String
)
