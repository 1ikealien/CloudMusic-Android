package com.example.cloudmusiclite.player

import android.content.Context
import android.media.AudioManager
import android.media.MediaPlayer
import com.example.cloudmusiclite.data.model.Song

object PlaybackManager {
    private var mediaPlayer: MediaPlayer? = null
    private var queue: List<Song> = emptyList()
    private var index: Int = -1
    private var preparing: Boolean = false
    private var prepared: Boolean = false
    private var shouldPlayWhenPrepared: Boolean = true

    fun currentSong(): Song? = queue.getOrNull(index)
    fun isPlaying(): Boolean = mediaPlayer?.isPlaying == true

    fun play(context: Context, songs: List<Song>, startIndex: Int) {
        queue = songs
        index = startIndex.coerceIn(songs.indices)
        playCurrent(context)
    }

    fun toggle() {
        if (preparing) {
            shouldPlayWhenPrepared = !shouldPlayWhenPrepared
            return
        }
        if (!prepared) return
        mediaPlayer?.let {
            runCatching {
                if (it.isPlaying) it.pause() else it.start()
            }
        }
    }

    fun next(context: Context) {
        if (queue.isEmpty()) return
        index = (index + 1) % queue.size
        playCurrent(context)
    }

    fun prev(context: Context) {
        if (queue.isEmpty()) return
        index = if (index - 1 < 0) queue.size - 1 else index - 1
        playCurrent(context)
    }

    fun seekTo(progress: Int) {
        if (!prepared) return
        runCatching { mediaPlayer?.seekTo(progress) }
    }

    fun duration(): Int {
        if (!prepared) return 0
        return runCatching { mediaPlayer?.duration ?: 0 }.getOrDefault(0)
    }

    fun position(): Int {
        if (!prepared) return 0
        return runCatching { mediaPlayer?.currentPosition ?: 0 }.getOrDefault(0)
    }

    fun setVolume(context: Context, volumeProgress: Int) {
        val am = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager
        val max = am.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
        am.setStreamVolume(AudioManager.STREAM_MUSIC, (volumeProgress * max) / 100, 0)
    }

    private fun playCurrent(context: Context) {
        val song = currentSong() ?: return
        mediaPlayer?.release()
        runCatching {
            preparing = true
            prepared = false
            shouldPlayWhenPrepared = true
            mediaPlayer = MediaPlayer().apply {
                setOnErrorListener { _, _, _ ->
                    preparing = false
                    prepared = false
                    runCatching { reset() }
                    true
                }
                setDataSource(song.streamUrl)
                setOnPreparedListener {
                    preparing = false
                    prepared = true
                    if (shouldPlayWhenPrepared) it.start()
                }
                setOnCompletionListener { next(context) }
                prepareAsync()
            }
        }.onFailure {
            preparing = false
            prepared = false
            mediaPlayer?.release()
            mediaPlayer = null
        }
    }
}
