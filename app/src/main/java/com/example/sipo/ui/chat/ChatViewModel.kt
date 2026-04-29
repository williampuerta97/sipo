package com.example.sipo.ui.chat

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ChatViewModel : ViewModel() {

    private val _mensajes = MutableLiveData<List<ChatMessage>>(emptyList())
    val mensajes: LiveData<List<ChatMessage>> = _mensajes

    fun asegurarDemoInicial(productoTitulo: String) {
        if (_mensajes.value.orEmpty().isNotEmpty()) return
        _mensajes.value = mensajesDemo(productoTitulo)
    }

    fun enviar(texto: String) {
        val limpio = texto.trim()
        if (limpio.isEmpty()) return
        val actual = _mensajes.value.orEmpty().toMutableList()
        actual.add(
            ChatMessage(
                tipo = ChatTipoMensaje.SALIENTE,
                texto = limpio,
                hora = horaActual()
            )
        )
        _mensajes.value = actual
    }

    private fun mensajesDemo(productoTitulo: String): List<ChatMessage> {
        val oferta = if (productoTitulo.isNotBlank()) {
            "*María aceptó la oferta: $productoTitulo*"
        } else {
            "*María aceptó la oferta: Samsung S21 por Bicicleta + \$70k*"
        }
        return listOf(
            ChatMessage(
                ChatTipoMensaje.SALIENTE,
                "Hola María, ¿seguimos con el intercambio del producto?",
                "3:55 PM"
            ),
            ChatMessage(
                ChatTipoMensaje.ENTRANTE,
                "Sí, confirmo el trueque. ¿Te parece si coordinamos entrega mañana?",
                "3:56 PM"
            ),
            ChatMessage(
                ChatTipoMensaje.SISTEMA,
                oferta,
                ""
            ),
            ChatMessage(
                ChatTipoMensaje.ENTRANTE,
                "Perfecto, te escribo cuando salga de clase.",
                "3:58 PM"
            )
        )
    }

    private fun horaActual(): String {
        val sdf = SimpleDateFormat("h:mm a", Locale.getDefault())
        return sdf.format(Date())
    }
}
