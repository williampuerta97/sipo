package com.example.sipo.ui.catalogo

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.sipo.data.FiltrosBusqueda
import com.example.sipo.data.Producto
import com.example.sipo.data.ProductoRepository

class CatalogoViewModel : ViewModel() {

    private val _productos = MutableLiveData<List<Producto>>()
    val productos: LiveData<List<Producto>> = _productos

    init {
        aplicarFiltros("")
    }

    fun aplicarFiltros(consultaEnCatalogo: String) {
        val base = ProductoRepository.todosLosProductos()
        val filtrados = base.filter { p ->
            val coincideCategoria = FiltrosBusqueda.categoria.isBlank() ||
                p.categoria.contains(FiltrosBusqueda.categoria, ignoreCase = true)
            val coincideUbicacion = FiltrosBusqueda.ubicacion.isBlank() ||
                p.ubicacion.contains(FiltrosBusqueda.ubicacion, ignoreCase = true)
            val claveGlobal = listOf(
                FiltrosBusqueda.palabrasClave,
                consultaEnCatalogo
            ).joinToString(" ").trim()
            val coincideClave = claveGlobal.isBlank() || listOf(
                p.titulo,
                p.descripcion,
                p.categoria,
                p.ubicacion
            ).any { it.contains(claveGlobal, ignoreCase = true) }
            coincideCategoria && coincideUbicacion && coincideClave
        }
        _productos.value = filtrados
    }
}
