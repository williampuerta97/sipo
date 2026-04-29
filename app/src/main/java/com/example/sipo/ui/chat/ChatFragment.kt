package com.example.sipo.ui.chat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sipo.databinding.FragmentChatBinding
import com.google.android.material.snackbar.Snackbar

class ChatFragment : Fragment() {

    private var _binding: FragmentChatBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: ChatViewModel
    private lateinit var adapter: MensajeAdapter

    private val productoId: String
        get() = requireArguments().getString("productoId").orEmpty()
    private val tituloProducto: String
        get() = requireArguments().getString("tituloProducto").orEmpty()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        viewModel = ViewModelProvider(this)[ChatViewModel::class.java]
        _binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.asegurarDemoInicial(tituloProducto)

        binding.textContactName.text = getString(com.example.sipo.R.string.chat_contact_name)
        binding.textContactStatus.text = getString(com.example.sipo.R.string.chat_status_online)

        binding.buttonChatBack.setOnClickListener {
            findNavController().navigateUp()
        }
        binding.buttonChatCall.setOnClickListener {
            Snackbar.make(binding.root, "Llamada de voz (demo).", Snackbar.LENGTH_SHORT).show()
        }
        binding.buttonAdjuntar.setOnClickListener {
            Snackbar.make(binding.root, "Adjuntar archivo (demo).", Snackbar.LENGTH_SHORT).show()
        }

        adapter = MensajeAdapter()
        binding.recyclerMensajes.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerMensajes.adapter = adapter

        viewModel.mensajes.observe(viewLifecycleOwner) { lista ->
            adapter.setMensajes(lista)
            if (lista.isNotEmpty()) {
                binding.recyclerMensajes.scrollToPosition(lista.lastIndex)
            }
        }

        binding.buttonEnviar.setOnClickListener { enviar() }
        binding.inputMensaje.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEND) {
                enviar()
                true
            } else {
                false
            }
        }
    }

    private fun enviar() {
        val texto = binding.inputMensaje.text?.toString().orEmpty()
        viewModel.enviar(texto)
        binding.inputMensaje.text = null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
