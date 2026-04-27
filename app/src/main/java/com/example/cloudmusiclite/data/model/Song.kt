package com.example.cloudmusiclite.data.model

data class Song(
    val id: Int,
    val title: String,
    val artist: String,
    val duration: Long,
    val coverUrl: String,
    val streamUrl: String
) {
    override fun toString(): String = "$title - $artist"
}
