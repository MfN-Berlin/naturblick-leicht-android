/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.Context
import android.content.res.Resources
import android.media.MediaPlayer
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.data.Species


@Composable
fun SpeciesSound(species: Species, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val name = "audio_${species.id}"
    val mp3Id = remember(name) {
        context.resources.getIdentifier(
            name,
            "raw",
            context.packageName
        )
    }

    if (context.resourceExists(mp3Id)) {
        PlayMp3Button(mp3Id, context, modifier)
    }
}

fun Context.resourceExists(resId: Int): Boolean {
    return try {
        this.resources.openRawResource(resId).close()
        true
    } catch (_: Resources.NotFoundException) {
        false
    }
}

@Composable
fun PlayMp3Button(mp3Id: Int, context: Context, modifier: Modifier = Modifier) {
    var mediaPlayer: MediaPlayer? by remember { mutableStateOf(null) }

    Button(onClick = {
        mediaPlayer?.release()

        mediaPlayer = MediaPlayer.create(context, mp3Id).apply {
            setOnCompletionListener {
                it.release()
                mediaPlayer = null
            }
            start()
        }
    }, modifier = modifier) {
        Icon(
            imageVector = Icons.Default.PlayArrow,
            contentDescription = "Play sound"
        )
        Spacer(Modifier.width(6.dp))
        Text("Anhören")
    }

    DisposableEffect(Unit) {
        onDispose {
            mediaPlayer?.release()
            mediaPlayer = null
        }
    }
}