package com.example.sipo.ui.busqueda

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.sipo.R
import com.example.sipo.data.FiltrosBusqueda
import com.example.sipo.databinding.FragmentBusquedaBinding
import com.google.android.material.snackbar.Snackbar

class BusquedaFragment : Fragment() {

    private var _binding: FragmentBusquedaBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        ViewModelProvider(this)[BusquedaViewModel::class.java]
        _binding = FragmentBusquedaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.inputCategoria.setText(FiltrosBusqueda.categoria)
        binding.inputUbicacion.setText(FiltrosBusqueda.ubicacion)
        binding.inputPalabras.setText(FiltrosBusqueda.palabrasClave)

        binding.buttonAplicar.setOnClickListener {
            FiltrosBusqueda.categoria = binding.inputCategoria.text?.toString().orEmpty().trim()
            FiltrosBusqueda.ubicacion = binding.inputUbicacion.text?.toString().orEmpty().trim()
            FiltrosBusqueda.palabrasClave = binding.inputPalabras.text?.toString().orEmpty().trim()
            Snackbar.make(binding.root, "Filtros aplicados. Vuelve al catálogo para ver resultados.", Snackbar.LENGTH_SHORT).show()
            findNavController().popBackStack(R.id.nav_catalogo, false)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
