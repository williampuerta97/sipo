package com.example.sipo.data

import com.example.sipo.R

data class Producto(
    val id: String,
    val titulo: String,
    val descripcion: String,
    val categoria: String,
    val ubicacion: String,
    val condicionIntercambio: String,
    val valorEstimado: String,
    val valoracion: Float = 4.5f,
    val esUsado: Boolean = true,
    /** Drawable en `res/drawable` para miniatura en catálogo y galería en detalle. */
    val imagenCatalogoResId: Int,
    val detalleParrafo1: String = "",
    val detalleParrafo2: String = "",
    val nombreVendedor: String = "William Puerta",
    val valoracionVendedor: Float = 4.8f,
    val intercambiosVendedor: Int = 120,
    val avatarVendedorResId: Int = R.drawable.catalog_avatar_seller
)
