package com.example.sipo.data

object FiltrosBusqueda {
    var categoria: String = ""
    var ubicacion: String = ""
    var palabrasClave: String = ""

    fun limpiar() {
        categoria = ""
        ubicacion = ""
        palabrasClave = ""
    }
}
