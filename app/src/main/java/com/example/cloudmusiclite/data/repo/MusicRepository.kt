package com.example.cloudmusiclite.data.repo

import android.content.Context
import android.content.SharedPreferences
import com.example.cloudmusiclite.data.model.Playlist
import com.example.cloudmusiclite.data.model.Song
import com.example.cloudmusiclite.data.remote.ApiClient
import com.example.cloudmusiclite.data.remote.PlaylistsResponse
import com.example.cloudmusiclite.data.remote.SongsResponse
import retrofit2.Call
import retrofit2.Callback

class MusicRepository(context: Context) {
    private val pref: SharedPreferences =
        context.getSharedPreferences("cloudmusic_lite", Context.MODE_PRIVATE)

    fun getDailyRecommend(): Call<SongsResponse> = ApiClient.api.dailyRecommend()

    fun search(q: String): Call<SongsResponse> = ApiClient.api.search(q)

    fun getPlaylists(callback: Callback<PlaylistsResponse>) {
        ApiClient.api.playlists().enqueue(callback)
    }

    fun mockSongs(): List<Song> = listOf(
        Song(
            id = 1,
            title = "晴天",
            artist = "周杰伦",
            duration = 269000,
            coverUrl = "https://picsum.photos/400?1",
            streamUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"
        ),
        Song(
            id = 2,
            title = "稻香",
            artist = "周杰伦",
            duration = 223000,
            coverUrl = "https://picsum.photos/400?2",
            streamUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3"
        ),
        Song(
            id = 3,
            title = "演员",
            artist = "薛之谦",
            duration = 252000,
            coverUrl = "https://picsum.photos/400?3",
            streamUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3"
        )
    )

    fun mockPlaylists(): List<Playlist> = listOf(
        Playlist(id = 100, name = "我喜欢的音乐"),
        Playlist(id = 101, name = "热门流行"),
        Playlist(id = 102, name = "每日推荐")
    )

    fun saveFavorite(song: Song) {
        val key = "fav_${song.id}"
        pref.edit().putString(key, "${song.title}|${song.artist}|${song.streamUrl}|${song.coverUrl}").apply()
    }

    fun getFavorites(): List<Song> {
        return pref.all
            .filter { it.key.startsWith("fav_") }
            .mapNotNull { entry ->
                val parts = entry.value.toString().split("|")
                if (parts.size < 4) return@mapNotNull null
                Song(
                    id = entry.key.removePrefix("fav_").toIntOrNull() ?: 0,
                    title = parts[0],
                    artist = parts[1],
                    duration = 0,
                    streamUrl = parts[2],
                    coverUrl = parts[3]
                )
            }
    }
}
