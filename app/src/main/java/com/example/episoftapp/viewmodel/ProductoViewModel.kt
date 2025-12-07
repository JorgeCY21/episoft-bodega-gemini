package com.example.episoftapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.episoftapp.model.Producto
import com.example.episoftapp.model.Venta

class ProductoViewModel : ViewModel() {

    // LiveData para observar los cambios en la lista de productos desde la Vista
    private val _listaProductos = MutableLiveData<List<Producto>>()
    val listaProductos: LiveData<List<Producto>> = _listaProductos

    // SIMULACIÓN DE REPOSITORIO DE DATOS EN MEMORIA
    private val repositorioProductos = mutableListOf<Producto>()
    private val repositorioVentas = mutableListOf<Venta>() // Para registrar ventas

    init {
        // Carga de datos de prueba
        repositorioProductos.add(Producto(nombre = "Coca Cola 2L", precio = 15.0, stock = 50, categoria = "Bebidas"))
        repositorioProductos.add(Producto(nombre = "Papas Lays", precio = 5.0, stock = 100, categoria = "Snacks"))
        cargarProductos()
    }

    fun cargarProductos() {
        // En una aplicación real, aquí se llamaría a la base de datos (Room/Firestore)
        _listaProductos.value = repositorioProductos.toList()
    }

    fun agregarProducto(producto: Producto) {
        repositorioProductos.add(producto)
        cargarProductos()
    }

    fun modificarProducto(productoActualizado: Producto) {
        val index = repositorioProductos.indexOfFirst { it.id == productoActualizado.id }
        if (index != -1) {
            repositorioProductos[index] = productoActualizado
            cargarProductos()
        }
    }

    fun eliminarProducto(idProducto: String) {
        repositorioProductos.removeAll { it.id == idProducto }
        cargarProductos()
    }

    fun obtenerProductoPorId(idProducto: String): Producto? {
        return repositorioProductos.find { it.id == idProducto }
    }

    fun registrarVenta(idProducto: String, cantidad: Int): Boolean {
        val producto = repositorioProductos.find { it.id == idProducto }

        if (producto != null && producto.stock >= cantidad) {
            // 1. Crear y registrar la venta
            val venta = Venta(
                idProducto = producto.id,
                nombreProducto = producto.nombre,
                cantidadVendida = cantidad,
                precioUnitario = producto.precio
            )
            repositorioVentas.add(venta)

            // 2. Actualizar el stock del producto
            producto.stock -= cantidad
            modificarProducto(producto)
            return true // Venta exitosa
        }
        return false // Stock insuficiente o producto no encontrado
    }
}