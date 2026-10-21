/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Copyright
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

@Composable
private fun LeftImage(
    image: Int,
    copyright: Copyright,
    modifier: Modifier = Modifier,
    isOnCard: Boolean,
    openFullScreen: () -> Unit
) {
    val layoutConfig = LocalLayoutConfig.current
    Column(modifier = modifier) {

        Box {
            Image(
                painterResource(image),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .clip(MaterialTheme.shapes.medium)
                    .aspectRatio(4f / 3f)
            )
            Button(
                openFullScreen,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(layoutConfig.defaultPadding)
            ) {
                Icon(
                    painter = painterResource(
                        R.drawable.zoom_in_24px
                    ),
                    contentDescription = null,
                    modifier = Modifier.size(layoutConfig.iconSize)
                )
            }
        }
        CopyrightText(copyright, isOnCard = isOnCard)
    }
}

@Composable
fun FullscreenImageDialog(
    imageId: Int,
    ttsModel: TTSViewModel,
    onDismiss: () -> Unit
) {
    val layoutConfig = LocalLayoutConfig.current
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {
            var containerSize by remember { mutableStateOf(IntSize.Zero) }
            var scale by remember { mutableFloatStateOf(1f) }
            var offset by remember { mutableStateOf(Offset.Zero) }

            val state = rememberTransformableState { zoomChange, offsetChange, _ ->
                val newScale = (scale * zoomChange).coerceIn(1f, 5f)

                val maxX = ((containerSize.width * (newScale - 1)) / 2f).coerceAtLeast(0f)
                val maxY = ((containerSize.height * (newScale - 1)) / 2f).coerceAtLeast(0f)
                val newOffset = offset + offsetChange * layoutConfig.moveSensitivity

                scale = newScale
                offset = Offset(
                    x = newOffset.x.coerceIn(-maxX, maxX),
                    y = newOffset.y.coerceIn(-maxY, maxY)
                )
            }

            Image(
                painterResource(imageId), contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .onSizeChanged { containerSize = it }
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale,
                        translationX = offset.x,
                        translationY = offset.y
                    )
                    .transformable(state = state),
                contentScale = ContentScale.Fit,
            )
            IconButton(
                text = "Zurück",
                resourceId = R.drawable.arrow_back_24px,
                onClick = onDismiss,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(layoutConfig.defaultPadding),
                colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
            )
            TTSButton(
                "Du kannst das Bild größer machen.\nLege dazu 2 Finger auf das Bild.\nZiehe die Finger auseinander.\nMit einem Finger verschiebst du das Bild.\nDrücke auf den grünen Knopf und das Bild schließt sich.",
                ttsModel,
                modifier = Modifier
                    .align(
                        Alignment.TopEnd
                    )
                    .padding(layoutConfig.defaultPadding)
            )
        }
    }
}

@Composable
fun DefaultLayout(
    modifier: Modifier = Modifier,
    leftImage: Int,
    leftImageCopyright: Copyright,
    ttsModel: TTSViewModel,
    isOnCard: Boolean = true,
    right: @Composable () -> Unit
) {
    var fullscreen by remember { mutableStateOf(false) }

    val orientation = LocalConfiguration.current.orientation
    val layoutConfig = LocalLayoutConfig.current
    if (fullscreen) {
        FullscreenImageDialog(
            imageId = leftImage,
            ttsModel,
            onDismiss = { fullscreen = false }
        )
    } else {
        if (orientation == ORIENTATION_LANDSCAPE) {
            Row(
                modifier = modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
            ) {
                LeftImage(
                    leftImage,
                    leftImageCopyright,
                    isOnCard = isOnCard,
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    fullscreen = true
                }
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    right()
                }
            }
        } else {
            Column(
                modifier = modifier,
                verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
            ) {
                LeftImage(leftImage, leftImageCopyright, isOnCard = isOnCard) {
                    fullscreen = true
                }
                Column {
                    right()
                }
            }
        }
    }

}