package com.example.cloudmusiclite.data.remote

import com.example.cloudmusiclite.data.model.Playlist
import com.example.cloudmusiclite.data.model.Song
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

data class SongsResponse(val songs: List<Song>)
data class PlaylistsResponse(val playlists: List<Playlist>)
data class VersionResponse(val version: String)

interface ApiService {
    @GET("api/recommend/daily")
    fun dailyRecommend(): Call<SongsResponse>

    @GET("api/search")
    fun search(@Query("q") q: String): Call<SongsResponse>

    @GET("api/playlists")
    fun playlists(): Call<PlaylistsResponse>

    @GET("api/playlists/{id}")
    fun playlistDetail(@Path("id") id: Int): Call<Playlist>

    @GET("api/settings/version")
    fun version(): Call<VersionResponse>
}
