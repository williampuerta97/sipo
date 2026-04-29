package com.example.sipo.ui.chat

enum class ChatTipoMensaje {
    SALIENTE,
    ENTRANTE,
    SISTEMA
}

data class ChatMessage(
    val tipo: ChatTipoMensaje,
    val texto: String,
    val hora: String
)
