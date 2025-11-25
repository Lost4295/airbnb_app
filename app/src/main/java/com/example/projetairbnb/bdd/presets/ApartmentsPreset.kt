package com.example.projetairbnb.bdd.presets

import com.example.projetairbnb.bdd.entity.ApartmentEntity

val presetApartments = listOf(
    ApartmentEntity(
        1, "Cozy Apartment in Paris", 120f, 0f,
        "A lovely apartment in the heart of Paris.",
        images = listOf("https://example.com/paris.jpg"),
        address = "12 Rue Exemple", city = "Paris"
    ),
    ApartmentEntity(
        2, "Modern Loft in New York", 200f, 0f,
        "A stylish loft in downtown New York.",
        images = listOf("https://example.com/ny.jpg"),
        address = "34 Avenue Exemple", city = "New York"
    ),
    ApartmentEntity(
        3, "Beach House in Miami", 250f, 0f,
        "A beautiful beach house with ocean views.",
        images = listOf("https://example.com/miami.jpg"),
        address = "56 Ocean Drive", city = "Miami"
    )
)
