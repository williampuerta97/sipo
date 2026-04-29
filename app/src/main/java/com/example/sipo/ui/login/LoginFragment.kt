package com.example.sipo.ui.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.PopupMenu
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.sipo.R
import com.example.sipo.data.SesionUsuario
import com.example.sipo.databinding.FragmentLoginBinding
import com.google.android.material.snackbar.Snackbar

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        ViewModelProvider(this)[LoginViewModel::class.java]
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (binding.inputEmail.text.isNullOrBlank()) {
            binding.inputEmail.setText("admin@sipo.com")
        }
        if (binding.inputPassword.text.isNullOrBlank()) {
            binding.inputPassword.setText("Admin.345")
        }

        binding.buttonLogin.setOnClickListener {
            val email = binding.inputEmail.text?.toString().orEmpty().trim()
            val password = binding.inputPassword.text?.toString().orEmpty()
            if (email.isBlank() || password.isBlank()) {
                Snackbar.make(binding.root, "Completa correo y contraseña.", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            SesionUsuario.email = email
            // Nombre en pantalla Perfil: cámbialo aquí (ej. tu nombre completo) o lee SharedPreferences.
            SesionUsuario.nombreMostrado = email.substringBefore("@").replaceFirstChar { it.titlecase() }
            SesionUsuario.autenticado = true
            binding.textLoginExito.isVisible = true
            binding.buttonLogin.isEnabled = false
            binding.root.postDelayed({
                if (!isAdded) return@postDelayed
                findNavController().navigate(R.id.action_nav_login_to_nav_perfil)
            }, 1400)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
