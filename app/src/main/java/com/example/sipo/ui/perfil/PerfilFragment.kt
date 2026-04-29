package com.example.sipo.ui.perfil

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.example.sipo.R
import com.example.sipo.data.SesionUsuario
import com.example.sipo.databinding.FragmentPerfilBinding

class PerfilFragment : Fragment() {

    private var _binding: FragmentPerfilBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        ViewModelProvider(this)[PerfilViewModel::class.java]
        _binding = FragmentPerfilBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.buttonCerrarSesion.setOnClickListener {
            SesionUsuario.cerrarSesion()
            findNavController().navigate(
                R.id.nav_login,
                null,
                NavOptions.Builder()
                    .setPopUpTo(findNavController().graph.startDestinationId, true)
                    .build()
            )
        }
        aplicarDatosPerfil()
    }

    override fun onResume() {
        super.onResume()
        if (_binding != null) aplicarDatosPerfil()
    }

    private fun aplicarDatosPerfil() {
        val auth = SesionUsuario.autenticado
        binding.textNombre.text = if (auth) SesionUsuario.nombreMostrado else "Invitado"
        binding.textEmail.text = SesionUsuario.email.ifBlank { getString(R.string.perfil_sin_sesion) }
        binding.textAvatarInitials.text = if (auth) inicialesDesde(SesionUsuario.nombreMostrado) else "?"
        binding.textPerfilEstado.text = getString(
            if (auth) R.string.perfil_badge_activo else R.string.perfil_badge_invitado
        )
        binding.textStatIntercambios.text = if (auth) "12" else "—"
        binding.textStatValoracion.text = if (auth) "4.8" else "—"
        binding.textUbicacion.text = if (auth) {
            getString(R.string.perfil_ubicacion_demo)
        } else {
            getString(R.string.perfil_ubicacion_sin_datos)
        }
        binding.textHistorial.text = if (auth) {
            getString(R.string.perfil_historial_demo)
        } else {
            getString(R.string.perfil_historial_invitado)
        }
        binding.buttonCerrarSesion.isVisible = auth
    }

    private fun inicialesDesde(nombre: String): String {
        val partes = nombre.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        return when {
            partes.size >= 2 ->
                "${partes[0].first().uppercaseChar()}${partes[1].first().uppercaseChar()}"
            partes.size == 1 && partes[0].length >= 2 -> partes[0].take(2).uppercase()
            partes.size == 1 && partes[0].isNotEmpty() -> partes[0].first().uppercaseChar().toString()
            else -> "?"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
