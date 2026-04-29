package com.example.sipo.ui.botones

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.sipo.databinding.FragmentBotonesBinding

class BotonesFragment : Fragment() {

    private var _binding: FragmentBotonesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBotonesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnPublicarProducto.setOnClickListener {
            binding.tvResultadoBoton.text = "Acción: publicar producto (demo)"
        }
        binding.btnEnviarOferta.setOnClickListener {
            binding.tvResultadoBoton.text = "Acción: enviar oferta de trueque (demo)"
        }
        binding.toggleCalificacion.setOnCheckedChangeListener { _, checked ->
            binding.tvResultadoBoton.text =
                if (checked) "Acción: usuario calificado" else "Acción: calificación removida"
        }
        binding.switchNotificaciones.setOnCheckedChangeListener { _, checked ->
            binding.tvResultadoBoton.text =
                if (checked) "Acción: notificaciones activadas" else "Acción: notificaciones desactivadas"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
