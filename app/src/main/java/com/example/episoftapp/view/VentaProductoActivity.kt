package com.example.episoftapp.view

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner // Usaremos un Spinner/Selector de ejemplo
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.episoftapp.R
import com.example.episoftapp.model.Producto
import com.example.episoftapp.viewmodel.ProductoViewModel

class VentaProductoActivity : AppCompatActivity() {
    private val viewModel: ProductoViewModel by viewModels()
    private lateinit var spProductos: Spinner
    private lateinit var etCantidadVendida: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_venta_producto)

        spProductos = findViewById(R.id.sp_productos)
        etCantidadVendida = findViewById(R.id.et_cantidad_vendida)
        val btnRegistrarVenta = findViewById<Button>(R.id.btn_registrar_venta)

        // Observar la lista de productos para llenar el Spinner
        viewModel.listaProductos.observe(this) { productos ->
            setupSpinner(productos)
        }
        viewModel.cargarProductos()

        btnRegistrarVenta.setOnClickListener {
            registrarVenta()
        }
    }

    private fun setupSpinner(productos: List<Producto>) {
        val nombres = productos.map { "${it.nombre} (Stock: ${it.stock})" }
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, nombres)
        spProductos.adapter = adapter
    }

    private fun registrarVenta() {
        val productos = viewModel.listaProductos.value ?: return

        if (spProductos.selectedItemPosition < 0 || productos.isEmpty()) {
            Toast.makeText(this, "No hay productos disponibles para la venta.", Toast.LENGTH_SHORT).show()
            return
        }

        val productoSeleccionado = productos[spProductos.selectedItemPosition]
        val cantidadStr = etCantidadVendida.text.toString()

        if (cantidadStr.isEmpty()) {
            Toast.makeText(this, "Ingrese la cantidad a vender.", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val cantidad = cantidadStr.toInt()
            if (cantidad <= 0) {
                Toast.makeText(this, "La cantidad debe ser mayor a cero.", Toast.LENGTH_SHORT).show()
                return
            }

            val exito = viewModel.registrarVenta(productoSeleccionado.id, cantidad)

            if (exito) {
                Toast.makeText(this, "Venta de $cantidad ${productoSeleccionado.nombre} registrada.", Toast.LENGTH_LONG).show()
                etCantidadVendida.setText("") // Limpiar campo
                viewModel.cargarProductos() // Refrescar la lista (y el stock en el spinner)
            } else {
                Toast.makeText(this, "Error: Stock insuficiente. Solo quedan ${productoSeleccionado.stock}.", Toast.LENGTH_LONG).show()
            }
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Ingrese una cantidad numérica válida.", Toast.LENGTH_SHORT).show()
        }
    }
}