package com.example.sipo.ui.catalogo

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.sipo.R
import com.example.sipo.databinding.FragmentCatalogoBinding

class CatalogoFragment : Fragment() {

    private var _binding: FragmentCatalogoBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: CatalogoViewModel
    private lateinit var adapter: ProductoAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        viewModel = ViewModelProvider(this)[CatalogoViewModel::class.java]
        _binding = FragmentCatalogoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = ProductoAdapter { producto ->
            findNavController().navigate(
                R.id.action_nav_catalogo_to_nav_detalle_producto,
                bundleOf("productoId" to producto.id)
            )
        }
        binding.recyclerProductos.layoutManager =
            GridLayoutManager(requireContext(), 2)
        binding.recyclerProductos.adapter = adapter

        viewModel.productos.observe(viewLifecycleOwner) { lista ->
            adapter.submitList(lista)
            binding.textEmpty.visibility = if (lista.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.inputBuscar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                viewModel.aplicarFiltros(s?.toString().orEmpty())
            }
        })
    }

    override fun onResume() {
        super.onResume()
        viewModel.aplicarFiltros(binding.inputBuscar.text?.toString().orEmpty())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
