package com.example.cloudmusiclite.ui.home

import com.example.cloudmusiclite.data.remote.SongsResponse
import com.example.cloudmusiclite.data.repo.MusicRepository
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomePresenter(
    private val view: HomeContract.View,
    private val repository: MusicRepository
) : HomeContract.Presenter {
    private var activeCall: Call<SongsResponse>? = null
    private var destroyed = false

    override fun loadDailyRecommend() {
        request(repository.getDailyRecommend())
    }

    override fun search(query: String) {
        request(repository.search(query))
    }

    override fun onDestroy() {
        destroyed = true
        activeCall?.cancel()
        activeCall = null
    }

    private fun request(call: Call<SongsResponse>) {
        activeCall?.cancel()
        activeCall = call
        call.enqueue(callback())
    }

    private fun callback() = object : Callback<SongsResponse> {
        override fun onResponse(call: Call<SongsResponse>, response: Response<SongsResponse>) {
            if (destroyed || call.isCanceled) return
            if (response.isSuccessful) {
                val remoteSongs = response.body()?.songs.orEmpty()
                if (remoteSongs.isNotEmpty()) {
                    view.showSongs(remoteSongs)
                } else {
                    view.showSongs(repository.mockSongs())
                    view.showError("当前为离线演示数据")
                }
            } else {
                view.showSongs(repository.mockSongs())
                view.showError("加载失败，已切换离线数据")
            }
        }

        override fun onFailure(call: Call<SongsResponse>, t: Throwable) {
            if (destroyed || call.isCanceled) return
            view.showSongs(repository.mockSongs())
            view.showError("网络错误，已切换离线数据")
        }
    }
}
