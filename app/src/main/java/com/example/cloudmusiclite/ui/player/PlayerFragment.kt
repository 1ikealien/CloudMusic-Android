package com.example.cloudmusiclite.ui.player

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.cloudmusiclite.R
import com.example.cloudmusiclite.databinding.FragmentPlayerBinding
import com.example.cloudmusiclite.player.PlaybackManager
import com.example.cloudmusiclite.ui.MainActivity

class PlayerFragment : Fragment(R.layout.fragment_player) {
    private var _binding: FragmentPlayerBinding? = null
    private val binding get() = _binding!!
    private val handler = Handler(Looper.getMainLooper())

    private val progressTask = object : Runnable {
        override fun run() {
            val b = _binding ?: return
            b.seekProgress.max = PlaybackManager.duration().coerceAtLeast(1)
            b.seekProgress.progress = PlaybackManager.position()
            updateSongInfo()
            handler.postDelayed(this, 1000)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentPlayerBinding.bind(view)
        updateSongInfo()

        binding.btnPlayPause.setOnClickListener {
            PlaybackManager.toggle()
            (activity as? MainActivity)?.refreshMiniPlayer()
        }
        binding.btnNext.setOnClickListener {
            PlaybackManager.next(requireContext())
            (activity as? MainActivity)?.refreshMiniPlayer()
        }
        binding.btnPrev.setOnClickListener {
            PlaybackManager.prev(requireContext())
            (activity as? MainActivity)?.refreshMiniPlayer()
        }
        binding.seekProgress.setOnSeekBarChangeListener(SimpleSeekChange {
            PlaybackManager.seekTo(it)
        })
        binding.seekVolume.setOnSeekBarChangeListener(SimpleSeekChange {
            PlaybackManager.setVolume(requireContext(), it)
        })
    }

    override fun onResume() {
        super.onResume()
        handler.post(progressTask)
    }

    override fun onPause() {
        super.onPause()
        handler.removeCallbacks(progressTask)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        handler.removeCallbacks(progressTask)
        _binding = null
    }

    private fun updateSongInfo() {
        val song = PlaybackManager.currentSong() ?: return
        val b = _binding ?: return
        b.tvSongTitle.text = song.title
        b.tvArtist.text = song.artist
        Glide.with(this).load(song.coverUrl).into(b.imgCover)
    }
}
