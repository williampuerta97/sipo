package com.example.sipo.ui.web

import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.sipo.databinding.FragmentWebBinding

class WebFragment : Fragment() {

    private var _binding: FragmentWebBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWebBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.wvContenidoWeb.settings.javaScriptEnabled = true
        binding.wvContenidoWeb.webViewClient = WebViewClient()
        binding.wvContenidoWeb.webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: android.webkit.WebView?, newProgress: Int) {
                binding.pbCargando.visibility = if (newProgress in 1..99) View.VISIBLE else View.GONE
                binding.pbCargando.progress = newProgress
            }
        }
        binding.btnCargarUrl.setOnClickListener { cargarUrl() }
        binding.etUrlWeb.setText(DEFAULT_URL)
        binding.wvContenidoWeb.loadUrl(DEFAULT_URL)
    }

    private fun cargarUrl() {
        var url = binding.etUrlWeb.text?.toString().orEmpty().trim()
        if (url.isEmpty()) {
            Toast.makeText(requireContext(), "Ingrese una URL", Toast.LENGTH_SHORT).show()
            return
        }
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            url = "https://$url"
        }
        if (!Patterns.WEB_URL.matcher(url).matches()) {
            Toast.makeText(requireContext(), "URL no válida", Toast.LENGTH_SHORT).show()
            return
        }
        binding.wvContenidoWeb.loadUrl(url)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val DEFAULT_URL = "https://developer.android.com"
    }
}
