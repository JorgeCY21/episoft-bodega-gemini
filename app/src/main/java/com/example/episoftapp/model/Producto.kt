package com.example.episoftapp.model

data class Producto(
    val id: String = java.util.UUID.randomUUID().toString(), // Identificador único
    var nombre: String,
    var precio: Double,
    var stock: Int,
    var categoria: String? = null
)