package com.example.cloudmusiclite.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.cloudmusiclite.R
import com.example.cloudmusiclite.databinding.ActivityMainBinding
import com.example.cloudmusiclite.player.PlaybackManager
import com.example.cloudmusiclite.ui.home.HomeFragment
import com.example.cloudmusiclite.ui.player.PlayerFragment
import com.example.cloudmusiclite.ui.playlist.PlaylistFragment
import com.example.cloudmusiclite.ui.profile.ProfileFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var currentTabId: Int = R.id.nav_home

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        openTab(R.id.nav_home)
        binding.bottomNav.setOnItemSelectedListener {
            if (it.itemId == currentTabId) return@setOnItemSelectedListener true
            openTab(it.itemId)
            true
        }

        binding.btnMiniPlay.setOnClickListener {
            PlaybackManager.toggle()
            refreshMiniPlayer()
        }
        binding.miniPlayer.setOnClickListener {
            binding.bottomNav.selectedItemId = R.id.nav_player
        }
    }

    override fun onResume() {
        super.onResume()
        refreshMiniPlayer()
    }

    private fun openTab(itemId: Int) {
        currentTabId = itemId
        val fragment = when (itemId) {
            R.id.nav_playlist -> PlaylistFragment()
            R.id.nav_player -> PlayerFragment()
            R.id.nav_profile -> ProfileFragment()
            else -> HomeFragment()
        }
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    fun refreshMiniPlayer() {
        val song = PlaybackManager.currentSong()
        binding.tvMiniSong.text = song?.let { "${it.title} - ${it.artist}" } ?: "暂无播放"
        binding.btnMiniPlay.setImageResource(
            if (PlaybackManager.isPlaying()) android.R.drawable.ic_media_pause
            else android.R.drawable.ic_media_play
        )
    }
}
