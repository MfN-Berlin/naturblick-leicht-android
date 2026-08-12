/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalContext
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species

@Composable
fun AudioButton(isPlaying: Boolean, s: Species, onClick: () -> Unit) {
    val context = LocalContext.current
    s.audioAssetName?.let { name ->
        IconButton(
            text = "$name anhören",
            resourceId = if (isPlaying) R.drawable.outline_stop_circle_24 else R.drawable.outline_play_circle_24,
            onClick = onClick)
        s.audioAssetUri?.let { uri ->
            DisposableEffect(isPlaying, s.id) {
                var player: Player? = null
                if (isPlaying) {
                    player = ExoPlayer.Builder(context).build()
                    player.setMediaItem(MediaItem.Builder().setUri(uri).build())
                    player.prepare()
                    player.playWhenReady = true
                }
                onDispose {
                    if (player != null) {
                        player.stop()
                        player.release()
                    }
                }
            }
        }
    }
}