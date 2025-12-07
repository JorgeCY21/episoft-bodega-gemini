package com.example.episoftapp.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.episoftapp.R // Asegúrate de tener R disponible

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btn_agregar_producto).setOnClickListener {
            startActivity(Intent(this, AgregarModificarProductoActivity::class.java).apply {
                putExtra("ES_MODIFICACION", false)
            })
        }
        findViewById<Button>(R.id.btn_lista_productos).setOnClickListener {
            startActivity(Intent(this, ListaProductosActivity::class.java))
        }
        findViewById<Button>(R.id.btn_venta_productos).setOnClickListener {
            startActivity(Intent(this, VentaProductoActivity::class.java))
        }
    }
}