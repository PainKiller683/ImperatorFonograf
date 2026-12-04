package com.example.vibeplayer

import android.content.Context
import android.media.MediaPlayer
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class AudioController(private val context: Context) {
    private var mediaPlayer: MediaPlayer? = null

    var isPlaying by mutableStateOf(false)
        private set
    var currentPositionMs by mutableIntStateOf(0)
        private set
    var durationMs by mutableIntStateOf(0)
        private set

    fun playTrack(track: Track, onTrackCompleted: () -> Unit) {
        stopAndRelease()

        val resId = track.audioResId
        if (resId == null) {
            isPlaying = true
            durationMs = 0
            currentPositionMs = 0
            return
        }

        val player = MediaPlayer.create(context, resId)
        mediaPlayer = player

        if (player != null) {
            durationMs = player.duration
            currentPositionMs = 0
            player.setOnCompletionListener {
                isPlaying = false
                currentPositionMs = 0
                onTrackCompleted()
            }
            player.start()
            isPlaying = true
        }
    }

    fun togglePlayPause(currentTrack: Track, onTrackCompleted: () -> Unit) {
        val player = mediaPlayer
        if (player == null) {
            playTrack(currentTrack, onTrackCompleted)
            return
        }

        if (player.isPlaying) {
            player.pause()
            isPlaying = false
        } else {
            player.start()
            isPlaying = true
        }
    }

    fun seekToFraction(fraction: Float) {
        val player = mediaPlayer ?: return
        if (durationMs > 0) {
            val newPos = (fraction * durationMs).toInt()
            player.seekTo(newPos)
            currentPositionMs = newPos
        }
    }

    fun updateProgress() {
        val player = mediaPlayer
        if (player != null && isPlaying) {
            currentPositionMs = player.currentPosition
        }
    }

    fun stopAndRelease() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
        isPlaying = false
    }
}

fun formatMillis(ms: Int): String {
    if (ms <= 0) return "0:00"
    val totalSeconds = ms / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return "%d:%02d".format(minutes, seconds)
}


