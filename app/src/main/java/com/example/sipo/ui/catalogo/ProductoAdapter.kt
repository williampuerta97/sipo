package com.example.sipo.ui.catalogo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.sipo.data.Producto
import com.example.sipo.databinding.ItemProductoBinding
import java.util.Locale

class ProductoAdapter(
    private val onItemClick: (Producto) -> Unit
) : ListAdapter<Producto, ProductoAdapter.ProductoViewHolder>(Diff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val binding = ItemProductoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductoViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ProductoViewHolder(
        private val binding: ItemProductoBinding,
        private val onItemClick: (Producto) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(producto: Producto) {
            binding.imageCatalogo.load(producto.imagenCatalogoResId) {
                crossfade(true)
            }
            binding.textTitulo.text = producto.titulo
            binding.textUbicacion.text = producto.ubicacion
            binding.textPrecio.text = producto.valorEstimado
            binding.textValoracion.text =
                String.format(Locale.getDefault(), "%.1f", producto.valoracion)
            binding.badgeUsado.visibility =
                if (producto.esUsado) View.VISIBLE else View.GONE
            binding.root.setOnClickListener { onItemClick(producto) }
        }
    }

    private object Diff : DiffUtil.ItemCallback<Producto>() {
        override fun areItemsTheSame(oldItem: Producto, newItem: Producto): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Producto, newItem: Producto): Boolean =
            oldItem == newItem
    }
}
