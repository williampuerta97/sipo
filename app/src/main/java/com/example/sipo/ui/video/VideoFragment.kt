package com.example.sipo.ui.video

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import coil.load
import com.example.sipo.R
import com.example.sipo.databinding.FragmentVideoBinding

class VideoFragment : Fragment() {

    companion object {
        /** Tutorial campus virtual — Politécnico Grancolombiano (canal oficial). */
        private const val VIDEO_POLI_YOUTUBE_ID = "g82UrbXuJ7Y"

        private fun youtubeThumbUrl(): String =
            "https://img.youtube.com/vi/$VIDEO_POLI_YOUTUBE_ID/hqdefault.jpg"

        private fun youtubeWatchUrl(): String =
            "https://www.youtube.com/watch?v=$VIDEO_POLI_YOUTUBE_ID"
    }

    private var _binding: FragmentVideoBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVideoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.imageYoutubeThumb.load(youtubeThumbUrl()) {
            crossfade(true)
            placeholder(R.drawable.bg_catalog_placeholder)
            error(R.drawable.bg_catalog_placeholder)
        }

        val abrirYoutube = {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(youtubeWatchUrl())))
        }
        binding.buttonAbrirVideoYoutube.setOnClickListener { abrirYoutube() }
        binding.imageYoutubeThumb.setOnClickListener { abrirYoutube() }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
