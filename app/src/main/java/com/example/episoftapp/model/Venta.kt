package com.example.episoftapp.model

data class Venta(
    val idVenta: String = java.util.UUID.randomUUID().toString(),
    val idProducto: String,
    val nombreProducto: String,
    val cantidadVendida: Int,
    val precioUnitario: Double,
    val totalVenta: Double = cantidadVendida * precioUnitario,
    val fechaVenta: Long = System.currentTimeMillis() // Timestamp
)