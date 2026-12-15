/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.SpeciesEntry
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.gray

@Composable
fun AudioButton(isPlaying: Boolean, s: SpeciesEntry, setIsPlaying: (Boolean) -> Unit) {
    val context = LocalContext.current
    s.audioAsset?.let { asset ->
        Column(modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(LocalLayoutConfig.current.halfPadding / 2)) {
            ToggleButton(
                checked = isPlaying,
                contentPadding = ButtonDefaults.MediumContentPadding,
                onCheckedChange = { checked ->
                    setIsPlaying(checked)
                },
                colors = ToggleButtonDefaults.toggleButtonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    checkedContainerColor = gray,
                    checkedContentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Icon(
                    painter = painterResource(if (isPlaying) R.drawable.outline_stop_circle_24 else R.drawable.outline_play_circle_24),
                    contentDescription = null,
                    modifier = Modifier.size(ButtonDefaults.MediumIconSize)
                )
                Spacer(modifier = Modifier.width(ButtonDefaults.MediumIconSpacing))
                ButtonText(if (isPlaying) "Stoppen" else "${asset.name} anhören")
            }
            Text(asset.caption, style = MaterialTheme.typography.bodyMediumEmphasized)
        }
        DisposableEffect(isPlaying, s.id) {
            var player: Player? = null
            if (isPlaying) {
                player = ExoPlayer.Builder(context).build()
                player.setMediaItem(MediaItem.Builder().setUri(asset.uri).build())
                player.prepare()
                player.addListener(object : Player.Listener {
                    override fun onIsPlayingChanged(isPlaying: Boolean) {
                        if (!isPlaying)
                            setIsPlaying(false)
                    }
                })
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