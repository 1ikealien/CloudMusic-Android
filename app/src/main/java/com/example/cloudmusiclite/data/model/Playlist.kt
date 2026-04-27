package com.example.cloudmusiclite.data.model

data class Playlist(
    val id: Int,
    val name: String,
    val songs: List<Song> = emptyList()
) {
    override fun toString(): String = name
}
