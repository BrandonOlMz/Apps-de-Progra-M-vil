package com.example.mitienda1.data

data class Product(
    val id: String = "",
    val name: String = "",
    val description: String = "", // <-- Agrega esta línea
    val price: Double = 0.0,
    val imageUrl: String = ""    // <-- opcional, si quieres soportar imágenes
)