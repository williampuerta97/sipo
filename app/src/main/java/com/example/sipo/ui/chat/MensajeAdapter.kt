package com.example.sipo.ui.chat

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.sipo.databinding.ItemMensajeEnviadoBinding
import com.example.sipo.databinding.ItemMensajeRecibidoBinding
import com.example.sipo.databinding.ItemMensajeSistemaBinding

class MensajeAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val items = mutableListOf<ChatMessage>()

    fun setMensajes(nuevaLista: List<ChatMessage>) {
        items.clear()
        items.addAll(nuevaLista)
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int): Int = when (items[position].tipo) {
        ChatTipoMensaje.SALIENTE -> VIEW_ENVIADO
        ChatTipoMensaje.ENTRANTE -> VIEW_RECIBIDO
        ChatTipoMensaje.SISTEMA -> VIEW_SISTEMA
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            VIEW_ENVIADO -> EnviadoVH(ItemMensajeEnviadoBinding.inflate(inflater, parent, false))
            VIEW_RECIBIDO -> RecibidoVH(ItemMensajeRecibidoBinding.inflate(inflater, parent, false))
            VIEW_SISTEMA -> SistemaVH(ItemMensajeSistemaBinding.inflate(inflater, parent, false))
            else -> error("Tipo de vista desconocido")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val msg = items[position]
        when (holder) {
            is EnviadoVH -> holder.bind(msg)
            is RecibidoVH -> holder.bind(msg)
            is SistemaVH -> holder.bind(msg)
        }
    }

    override fun getItemCount(): Int = items.size

    private class EnviadoVH(private val binding: ItemMensajeEnviadoBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(msg: ChatMessage) {
            binding.textMensaje.text = msg.texto
            binding.textHora.text = msg.hora
        }
    }

    private class RecibidoVH(private val binding: ItemMensajeRecibidoBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(msg: ChatMessage) {
            binding.textMensaje.text = msg.texto
            binding.textHora.text = msg.hora
        }
    }

    private class SistemaVH(private val binding: ItemMensajeSistemaBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(msg: ChatMessage) {
            binding.textMensaje.text = msg.texto
        }
    }

    companion object {
        private const val VIEW_ENVIADO = 1
        private const val VIEW_RECIBIDO = 2
        private const val VIEW_SISTEMA = 3
    }
}
