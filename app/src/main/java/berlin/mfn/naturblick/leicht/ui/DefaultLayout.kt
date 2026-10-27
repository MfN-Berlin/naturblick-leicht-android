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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.layout
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.SpeciesImage
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.white
import berlin.mfn.naturblick.leicht.ui.theme.black
import berlin.mfn.naturblick.leicht.ui.theme.iconRowPadding
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import kotlinx.coroutines.launch

@Composable
private fun ImageOverlayButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val layoutConfig = LocalLayoutConfig.current
    Button(
        onClick,
        modifier = modifier.size(layoutConfig.iconSize + iconRowPadding * 2),
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = black.copy(alpha = 0.5f),
            contentColor = white
        )
    ) {
        content()
    }
}

@Composable
private fun LeftImage(
    images: List<SpeciesImage>,
    pagerState: PagerState,
    modifier: Modifier = Modifier,
    isOnCard: Boolean,
    openFullScreen: () -> Unit
) {
    val layoutConfig = LocalLayoutConfig.current
    val scope = rememberCoroutineScope()
    Column(modifier = modifier) {
        Box {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .clip(MaterialTheme.shapes.medium)
                    .aspectRatio(4f / 3f)
            ) { page ->
                Image(
                    painterResource(images[page].resourceId),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            if (pagerState.currentPage > 0) {
                ImageOverlayButton(
                    { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) } },
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(layoutConfig.halfPadding)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = "Bild zurück",
                        modifier = Modifier.size(layoutConfig.iconSize)
                    )
                }
            }
            if (pagerState.currentPage < images.lastIndex) {
                ImageOverlayButton(
                    { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) } },
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(layoutConfig.halfPadding)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = "Bild weiter",
                        modifier = Modifier.size(layoutConfig.iconSize)
                    )
                }
            }
            if (images.size > 1) {
                Text(
                    "${pagerState.currentPage + 1}/${images.size}",
                    style = MaterialTheme.typography.labelSmall,
                    color = white,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(layoutConfig.halfPadding)
                        .background(black.copy(alpha = 0.5f), CircleShape)
                        .padding(horizontal = layoutConfig.halfPadding, vertical = iconRowPadding)
                        .semantics {
                            contentDescription = "Bild ${pagerState.currentPage + 1} von ${images.size}"
                        }
                )
            }
            ImageOverlayButton(
                openFullScreen,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(layoutConfig.halfPadding)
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
        // Alle Copyright-Texte werden gemessen, damit die Höhe beim Blättern gleich bleibt.
        // Platziert (und damit sichtbar und klickbar) wird nur der Text des aktuellen Bildes.
        Box {
            images.forEachIndexed { index, image ->
                if (index == pagerState.currentPage) {
                    CopyrightText(image.copyright, isOnCard = isOnCard)
                } else {
                    Box(modifier = Modifier.layout { measurable, constraints ->
                        val placeable = measurable.measure(constraints)
                        // Box nimmt width / height Platz ein, aber platziert am Ende doch nix drin
                        layout(placeable.width, placeable.height) {}
                    }) {
                        CopyrightText(image.copyright, isOnCard = isOnCard)
                    }
                }
            }
        }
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
fun ImageGallery(
    images: List<SpeciesImage>,
    ttsModel: TTSViewModel,
    modifier: Modifier = Modifier,
    isOnCard: Boolean = true
) {
    var fullscreen by remember { mutableStateOf(false) }
    val pagerState = rememberPagerState { images.size }
    if (fullscreen) {
        FullscreenImageDialog(
            imageId = images[pagerState.currentPage].resourceId,
            ttsModel,
            onDismiss = { fullscreen = false }
        )
    }
    LeftImage(images, pagerState, modifier, isOnCard = isOnCard) {
        fullscreen = true
    }
}

@Composable
fun DefaultLayout(
    modifier: Modifier = Modifier,
    image: SpeciesImage,
    ttsModel: TTSViewModel,
    isOnCard: Boolean = true,
    right: @Composable () -> Unit
) {
    val orientation = LocalConfiguration.current.orientation
    val layoutConfig = LocalLayoutConfig.current
    if (orientation == ORIENTATION_LANDSCAPE) {
        Row(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
        ) {
            ImageGallery(
                listOf(image),
                ttsModel,
                isOnCard = isOnCard,
                modifier = Modifier.weight(1f, fill = false)
            )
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
            ImageGallery(listOf(image), ttsModel, isOnCard = isOnCard)
            Column {
                right()
            }
        }
    }
}
