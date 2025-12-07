package com.example.episoftapp.view

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.episoftapp.R
import com.example.episoftapp.model.Producto
import com.example.episoftapp.viewmodel.ProductoViewModel

class ListaProductosActivity : AppCompatActivity() {
    private val viewModel: ProductoViewModel by viewModels()
    private lateinit var productoAdapter: ProductoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_productos)

        val recyclerView = findViewById<RecyclerView>(R.id.recycler_productos)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Inicializar el Adaptador con las acciones de click
        productoAdapter = ProductoAdapter(
            onEditClick = { producto -> iniciarEdicion(producto) },
            onDeleteClick = { producto -> confirmarEliminacion(producto) }
        )
        recyclerView.adapter = productoAdapter

        // Observar la lista de productos del ViewModel
        viewModel.listaProductos.observe(this) { productos ->
            productoAdapter.submitList(productos) // Actualiza el RecyclerView automáticamente
        }

        viewModel.cargarProductos()
    }

    private fun iniciarEdicion(producto: Producto) {
        val intent = Intent(this, AgregarModificarProductoActivity::class.java).apply {
            putExtra("ES_MODIFICACION", true)
            putExtra("PRODUCTO_ID", producto.id)
        }
        startActivity(intent)
    }

    private fun confirmarEliminacion(producto: Producto) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar Producto")
            .setMessage("¿Estás seguro de que deseas eliminar ${producto.nombre}?")
            .setPositiveButton("Sí, Eliminar") { _, _ ->
                viewModel.eliminarProducto(producto.id)
                Toast.makeText(this, "${producto.nombre} eliminado.", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    // Para asegurar que la lista se refresque cuando volvemos de editar/agregar
    override fun onResume() {
        super.onResume()
        viewModel.cargarProductos()
    }
}