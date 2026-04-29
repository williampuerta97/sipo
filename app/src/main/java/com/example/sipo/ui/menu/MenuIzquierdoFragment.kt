package com.example.sipo.ui.menu

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.example.sipo.R
import com.example.sipo.databinding.FragmentIzquierdoBinding

class MenuIzquierdoFragment : Fragment() {

    interface MenuCallback {
        fun onMenuOptionSelected(option: String)
    }

    private var callback: MenuCallback? = null
    private var _binding: FragmentIzquierdoBinding? = null
    private val binding get() = _binding!!

    override fun onAttach(context: Context) {
        super.onAttach(context)
        callback = context as? MenuCallback
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentIzquierdoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val opciones = resources.getStringArray(R.array.menu_izquierdo_items).toList()
        val adapter = ArrayAdapter(
            requireContext(),
            R.layout.item_menu,
            R.id.tv_item_text,
            opciones
        )
        binding.lvMenuOpciones.adapter = adapter
        binding.lvMenuOpciones.setOnItemClickListener { _, _, position, _ ->
            callback?.onMenuOptionSelected(opciones[position])
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onDetach() {
        super.onDetach()
        callback = null
    }
}
