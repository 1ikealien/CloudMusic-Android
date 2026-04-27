package com.example.cloudmusiclite.ui.playlist

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.cloudmusiclite.R
import com.example.cloudmusiclite.data.model.Playlist
import com.example.cloudmusiclite.data.repo.MusicRepository
import com.example.cloudmusiclite.databinding.FragmentPlaylistBinding

class PlaylistFragment : Fragment(R.layout.fragment_playlist), PlaylistContract.View {
    private var _binding: FragmentPlaylistBinding? = null
    private lateinit var presenter: PlaylistContract.Presenter
    private var playlists: List<Playlist> = emptyList()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentPlaylistBinding.bind(view)
        presenter = PlaylistPresenter(this, MusicRepository(requireContext()))
        presenter.loadPlaylists()

        _binding?.listPlaylist?.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(requireContext(), "已打开：${playlists[position].name}", Toast.LENGTH_SHORT).show()
        }
    }

    override fun showPlaylists(playlists: List<Playlist>) {
        val ctx = context ?: return
        val b = _binding ?: return
        this.playlists = playlists
        b.listPlaylist.adapter = ArrayAdapter(ctx, android.R.layout.simple_list_item_1, playlists)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
