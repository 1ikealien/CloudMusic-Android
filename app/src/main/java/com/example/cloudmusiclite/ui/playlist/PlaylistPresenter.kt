package com.example.cloudmusiclite.ui.playlist

import com.example.cloudmusiclite.data.remote.PlaylistsResponse
import com.example.cloudmusiclite.data.repo.MusicRepository
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PlaylistPresenter(
    private val view: PlaylistContract.View,
    private val repository: MusicRepository
) : PlaylistContract.Presenter {
    override fun loadPlaylists() {
        // 先给默认歌单，避免无网络时页面空白。
        view.showPlaylists(repository.mockPlaylists())
        repository.getPlaylists(object : Callback<PlaylistsResponse> {
            override fun onResponse(
                call: Call<PlaylistsResponse>,
                response: Response<PlaylistsResponse>
            ) {
                val remotePlaylists = response.body()?.playlists.orEmpty()
                if (remotePlaylists.isNotEmpty()) {
                    view.showPlaylists(remotePlaylists)
                } else {
                    view.showPlaylists(repository.mockPlaylists())
                }
            }

            override fun onFailure(call: Call<PlaylistsResponse>, t: Throwable) {
                view.showPlaylists(repository.mockPlaylists())
            }
        })
    }
}
