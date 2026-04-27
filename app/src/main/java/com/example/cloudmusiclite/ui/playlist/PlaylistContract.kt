package com.example.cloudmusiclite.ui.playlist

import com.example.cloudmusiclite.data.model.Playlist

interface PlaylistContract {
    interface View {
        fun showPlaylists(playlists: List<Playlist>)
    }

    interface Presenter {
        fun loadPlaylists()
    }
}
