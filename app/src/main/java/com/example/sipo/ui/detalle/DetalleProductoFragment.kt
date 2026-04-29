package com.example.sipo.ui.detalle

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.content.ContextCompat
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import coil.load
import com.example.sipo.R
import com.example.sipo.data.Producto
import com.example.sipo.data.ProductoRepository
import com.example.sipo.databinding.FragmentDetalleProductoBinding
import com.google.android.material.snackbar.Snackbar
import java.util.Locale

class DetalleProductoFragment : Fragment() {

    private var _binding: FragmentDetalleProductoBinding? = null
    private val binding get() = _binding!!

    private val productoId: String
        get() = requireArguments().getString("productoId").orEmpty()

    private var indiceImagen: Int = 0
    private lateinit var thumbs: List<ImageView>
    private var imagenProductoResId: Int = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetalleProductoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val producto = ProductoRepository.obtenerPorId(productoId)
        if (producto == null) {
            binding.textTitulo.text = getString(R.string.detalle_producto_no_encontrado)
            binding.buttonSolicitar.isEnabled = false
            return
        }

        thumbs = listOf(binding.thumb1, binding.thumb2, binding.thumb3, binding.thumb4)
        imagenProductoResId = producto.imagenCatalogoResId

        enlazarTextos(producto)
        enlazarGaleria()
        enlazarVendedor(producto)

        binding.buttonVerPerfil.setOnClickListener {
            Snackbar.make(binding.root, R.string.detalle_snackbar_perfil_demo, Snackbar.LENGTH_SHORT).show()
        }

        binding.buttonSolicitar.setOnClickListener {
            findNavController().navigate(
                R.id.action_nav_detalle_producto_to_nav_chat,
                bundleOf(
                    "productoId" to producto.id,
                    "tituloProducto" to producto.titulo
                )
            )
        }
    }

    private fun enlazarTextos(producto: Producto) {
        binding.textTitulo.text = producto.titulo
        val estadoEtiqueta =
            if (producto.esUsado) getString(R.string.catalogo_badge_usado) else getString(R.string.detalle_estado_nuevo)
        binding.textValor.text = "${producto.valorEstimado} COP | $estadoEtiqueta"
        binding.textMeta.text = producto.detalleParrafo1.ifBlank { producto.descripcion }
        binding.textDescripcion.text = producto.detalleParrafo2
        binding.textTipoIntercambio.text = producto.condicionIntercambio

        binding.textVendedorNombre.text = producto.nombreVendedor
        binding.textVendedorRating.text = getString(
            R.string.detalle_seller_rating,
            String.format(Locale.getDefault(), "%.1f", producto.valoracionVendedor)
        )
        binding.textVendedorIntercambios.text =
            getString(R.string.detalle_seller_trades, producto.intercambiosVendedor)
    }

    private fun enlazarVendedor(producto: Producto) {
        binding.imageVendedor.load(producto.avatarVendedorResId) {
            crossfade(true)
            placeholder(R.drawable.catalog_avatar_seller)
            error(R.drawable.catalog_avatar_seller)
        }
    }

    private fun enlazarGaleria() {
        if (imagenProductoResId == 0) {
            binding.imagePrincipalProducto.setImageDrawable(null)
            binding.imagePrincipalProducto.setBackgroundResource(R.drawable.bg_catalog_placeholder)
            thumbs.forEach { it.isVisible = false }
            return
        }

        thumbs.forEach { it.isVisible = true }
        thumbs.forEachIndexed { idx, iv ->
            iv.load(imagenProductoResId) {
                crossfade(true)
                placeholder(R.drawable.bg_catalog_placeholder)
                error(R.drawable.bg_catalog_placeholder)
            }
            iv.setOnClickListener { seleccionarMiniatura(idx) }
        }
        seleccionarMiniatura(0)
    }

    private fun seleccionarMiniatura(i: Int) {
        if (imagenProductoResId == 0) return
        indiceImagen = i.coerceIn(0, thumbs.lastIndex)
        binding.imagePrincipalProducto.load(imagenProductoResId) {
            crossfade(true)
            placeholder(R.drawable.bg_catalog_placeholder)
            error(R.drawable.bg_catalog_placeholder)
        }
        thumbs.forEachIndexed { idx, iv ->
            iv.background = ContextCompat.getDrawable(
                requireContext(),
                if (idx == indiceImagen) R.drawable.bg_thumb_selected else R.drawable.bg_thumb_normal
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
