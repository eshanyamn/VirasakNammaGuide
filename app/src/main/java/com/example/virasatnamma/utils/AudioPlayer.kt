package com.example.virasatnamma.utils

import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer

class AudioPlayer(private val context: Context) {

    private var player: ExoPlayer? = null

    fun play(audioName: String) {
        stop()
        val resId = context.resources.getIdentifier(audioName, "raw", context.packageName)
        if (resId == 0) return
        val uri = android.net.Uri.parse("android.resource://${context.packageName}/$resId")
        player = ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri(uri))
            prepare()
            play()
        }
    }

    fun pause() {
        player?.pause()
    }

    fun resume() {
        player?.play()
    }

    fun stop() {
        player?.stop()
        player?.release()
        player = null
    }

    fun isPlaying(): Boolean = player?.isPlaying ?: false

    fun release() {
        stop()
    }
}
