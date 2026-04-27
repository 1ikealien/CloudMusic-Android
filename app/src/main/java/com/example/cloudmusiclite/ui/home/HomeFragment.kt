package com.example.cloudmusiclite.ui.home

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.cloudmusiclite.R
import com.example.cloudmusiclite.data.model.Song
import com.example.cloudmusiclite.data.repo.MusicRepository
import com.example.cloudmusiclite.databinding.FragmentHomeBinding
import com.example.cloudmusiclite.player.PlaybackManager
import com.example.cloudmusiclite.ui.MainActivity

class HomeFragment : Fragment(R.layout.fragment_home), HomeContract.View {
    private var _binding: FragmentHomeBinding? = null
    private lateinit var presenter: HomeContract.Presenter
    private var songs: List<Song> = emptyList()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)
        presenter = HomePresenter(this, MusicRepository(requireContext()))

        presenter.loadDailyRecommend()
        _binding?.btnSearch?.setOnClickListener {
            val keyword = _binding?.etSearch?.text?.toString()?.trim().orEmpty()
            if (keyword.isEmpty()) {
                presenter.loadDailyRecommend()
            } else {
                presenter.search(keyword)
            }
        }

        _binding?.listSongs?.setOnItemClickListener { _, _, position, _ ->
            PlaybackManager.play(requireContext(), songs, position)
            (activity as? MainActivity)?.refreshMiniPlayer()
        }

        _binding?.listSongs?.setOnItemLongClickListener { _, _, position, _ ->
            MusicRepository(requireContext()).saveFavorite(songs[position])
            Toast.makeText(requireContext(), "已收藏到我喜欢的音乐", Toast.LENGTH_SHORT).show()
            true
        }
    }

    override fun showSongs(songs: List<Song>) {
        val ctx = context ?: return
        val b = _binding ?: return
        this.songs = songs
        b.listSongs.adapter = ArrayAdapter(ctx, android.R.layout.simple_list_item_1, songs)
    }

    override fun showError(message: String) {
        val ctx = context ?: return
        Toast.makeText(ctx, message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        presenter.onDestroy()
        super.onDestroyView()
        _binding = null
    }
}
