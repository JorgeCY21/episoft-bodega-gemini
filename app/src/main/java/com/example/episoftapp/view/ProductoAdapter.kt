package com.example.episoftapp.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.episoftapp.R
import com.example.episoftapp.model.Producto

class ProductoAdapter(
    private val onEditClick: (Producto) -> Unit,
    private val onDeleteClick: (Producto) -> Unit
) : ListAdapter<Producto, ProductoAdapter.ProductoViewHolder>(ProductoDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_producto, parent, false)
        return ProductoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        val producto = getItem(position)
        holder.bind(producto)
    }

    inner class ProductoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvNombre: TextView = itemView.findViewById(R.id.tv_nombre)
        private val tvPrecio: TextView = itemView.findViewById(R.id.tv_precio)
        private val tvStock: TextView = itemView.findViewById(R.id.tv_stock)
        private val btnEditar: Button = itemView.findViewById(R.id.btn_editar)
        private val btnEliminar: Button = itemView.findViewById(R.id.btn_eliminar)

        fun bind(producto: Producto) {
            tvNombre.text = producto.nombre
            tvPrecio.text = "Precio: $${String.format("%.2f", producto.precio)}"
            tvStock.text = "Stock: ${producto.stock}"

            btnEditar.setOnClickListener { onEditClick(producto) }
            btnEliminar.setOnClickListener { onDeleteClick(producto) }
        }
    }
}

class ProductoDiffCallback : DiffUtil.ItemCallback<Producto>() {
    override fun areItemsTheSame(oldItem: Producto, newItem: Producto): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Producto, newItem: Producto): Boolean {
        return oldItem == newItem
    }
}