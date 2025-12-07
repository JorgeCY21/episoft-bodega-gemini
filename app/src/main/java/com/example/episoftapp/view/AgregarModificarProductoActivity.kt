package com.example.episoftapp.view

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.episoftapp.R
import com.example.episoftapp.model.Producto
import com.example.episoftapp.viewmodel.ProductoViewModel

class AgregarModificarProductoActivity : AppCompatActivity() {
    private val viewModel: ProductoViewModel by viewModels()

    private lateinit var etNombre: EditText
    private lateinit var etPrecio: EditText
    private lateinit var etStock: EditText
    private lateinit var etCategoria: EditText
    private lateinit var btnGuardarActualizar: Button

    private var productoId: String? = null
    private var esModificacion = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_modificar_producto)

        // Inicializar vistas (asume IDs de ejemplo en el layout XML)
        etNombre = findViewById(R.id.et_nombre)
        etPrecio = findViewById(R.id.et_precio)
        etStock = findViewById(R.id.et_stock)
        etCategoria = findViewById(R.id.et_categoria)
        btnGuardarActualizar = findViewById(R.id.btn_guardar_actualizar)

        esModificacion = intent.getBooleanExtra("ES_MODIFICACION", false)
        productoId = intent.getStringExtra("PRODUCTO_ID")

        if (esModificacion && productoId != null) {
            val producto = viewModel.obtenerProductoPorId(productoId!!)
            if (producto != null) {
                // Rellenar formulario con datos del producto
                etNombre.setText(producto.nombre)
                etPrecio.setText(producto.precio.toString())
                etStock.setText(producto.stock.toString())
                etCategoria.setText(producto.categoria)
                btnGuardarActualizar.text = "Actualizar Producto"
            }
        } else {
            btnGuardarActualizar.text = "Guardar Producto"
        }

        btnGuardarActualizar.setOnClickListener {
            guardarOActualizarProducto()
        }
    }

    private fun guardarOActualizarProducto() {
        // Validación básica
        val nombre = etNombre.text.toString()
        val precioStr = etPrecio.text.toString()
        val stockStr = etStock.text.toString()
        val categoria = etCategoria.text.toString().ifEmpty { null }

        if (nombre.isEmpty() || precioStr.isEmpty() || stockStr.isEmpty()) {
            Toast.makeText(this, "Debe completar Nombre, Precio y Stock.", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val precio = precioStr.toDouble()
            val stock = stockStr.toInt()

            if (esModificacion && productoId != null) {
                // MODIFICAR
                val productoActualizado = Producto(productoId!!, nombre, precio, stock, categoria)
                viewModel.modificarProducto(productoActualizado)
                Toast.makeText(this, "Producto actualizado.", Toast.LENGTH_SHORT).show()
            } else {
                // AGREGAR
                val nuevoProducto = Producto(nombre = nombre, precio = precio, stock = stock, categoria = categoria)
                viewModel.agregarProducto(nuevoProducto)
                Toast.makeText(this, "Producto agregado.", Toast.LENGTH_SHORT).show()
            }
            finish()
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Precio y Stock deben ser números válidos.", Toast.LENGTH_SHORT).show()
        }
    }
}