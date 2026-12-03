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
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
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
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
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

const val back = "Zurück"

@Composable
private fun ImageOverlayButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconSize: Dp = LocalLayoutConfig.current.iconSize,
    content: @Composable () -> Unit
) {
    Button(
        onClick,
        modifier = modifier.size(iconSize + iconRowPadding * 2),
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
    openFullScreen: () -> Unit
) {
    val layoutConfig = LocalLayoutConfig.current
    val scope = rememberCoroutineScope()
    var showCopyright by remember { mutableStateOf(false) }
    if (showCopyright) {
        AlertDialog(
            onDismissRequest = { showCopyright = false },
            text = { CopyrightText(images[pagerState.currentPage].copyright, isOnCard = true) },
            confirmButton = {
                TextButton({ showCopyright = false }) {
                    Text("Schließen")
                }
            }
        )
    }
    Box(modifier = modifier) {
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
                alignment = images[page].alignment,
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
        val copyrightIconSize = layoutConfig.iconSize * 0.4f
        ImageOverlayButton(
            { showCopyright = true },
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(layoutConfig.halfPadding),
            iconSize = copyrightIconSize
        ) {
            Icon(
                painter = painterResource(R.drawable.copyright_24),
                contentDescription = "Bild-Rechte",
                modifier = Modifier.size(copyrightIconSize)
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
}

@Composable
fun FullscreenImageDialog(
    imageId: Int,
    ttsModel: TTSViewModel,
    onDismiss: () -> Unit
) {
    val layoutConfig = LocalLayoutConfig.current
    val currentDensity = LocalDensity.current
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        CompositionLocalProvider(
            LocalDensity provides currentDensity
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .windowInsetsPadding(WindowInsets.systemBars),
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
                    text = back,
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
}

@Composable
fun ImageGallery(
    images: List<SpeciesImage>,
    ttsModel: TTSViewModel,
    modifier: Modifier = Modifier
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
    val caption = images[pagerState.currentPage].caption
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(LocalLayoutConfig.current.halfPadding / 2)
    ) {
        LeftImage(images, pagerState) {
            fullscreen = true
        }
        if (caption != null) {
            Text(caption, style = MaterialTheme.typography.bodyMediumEmphasized)
        }
    }
}

@Composable
fun DefaultLayout(
    modifier: Modifier = Modifier,
    image: SpeciesImage,
    ttsModel: TTSViewModel,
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
            ImageGallery(listOf(image), ttsModel)
            Column {
                right()
            }
        }
    }
}
