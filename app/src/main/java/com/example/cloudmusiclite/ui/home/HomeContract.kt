package com.example.cloudmusiclite.ui.home

import com.example.cloudmusiclite.data.model.Song

interface HomeContract {
    interface View {
        fun showSongs(songs: List<Song>)
        fun showError(message: String)
    }

    interface Presenter {
        fun loadDailyRecommend()
        fun search(query: String)
        fun onDestroy()
    }
}
