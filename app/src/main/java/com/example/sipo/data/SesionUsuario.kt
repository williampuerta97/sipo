package com.example.sipo.data

object SesionUsuario {
    var nombreMostrado: String = "Invitado"
    var email: String = ""
    var autenticado: Boolean = false

    fun cerrarSesion() {
        autenticado = false
        email = ""
        nombreMostrado = "Invitado"
    }
}
