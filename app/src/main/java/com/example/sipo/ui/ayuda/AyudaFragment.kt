package com.example.sipo.ui.ayuda

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.sipo.databinding.FragmentAyudaBinding

class AyudaFragment : Fragment() {

    private var _binding: FragmentAyudaBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        ViewModelProvider(this)[AyudaViewModel::class.java]
        _binding = FragmentAyudaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.textAyuda.text = AYUDA_TEXTO
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val AYUDA_TEXTO =
            "SIPO facilita permutas y acuerdos con posible encime.\n\n" +
                "• Revisa la reputación del otro usuario antes de acordar.\n" +
                "• Usa el chat solo para coordinar el intercambio.\n" +
                "• Los pagos adicionales (encime) se gestionan fuera de la app en esta versión.\n" +
                "• Puedes reportar comportamientos sospechosos desde el perfil (próximamente).\n\n" +
                "Para más información consulta con tu docente o el equipo del proyecto."
    }
}
