/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Badge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.ui.theme.signalDarkFun

@Composable
fun BoxScope.SeenBadge() {
    Badge(
        containerColor = signalDarkFun,
        modifier = Modifier.align(Alignment.TopStart).padding(8.dp)
    ) {
        Text("Gesehen")
    }
}

@Composable
fun SpeciesImage(
    species: Species,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    seenBadge: @Composable (BoxScope.() -> Unit) = {}
) {
    val context = LocalContext.current

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        val name = "avatar_${species.id}"

        val drawableId = remember(name) {
            context.resources.getIdentifier(
                name,
                "drawable",
                context.packageName
            )
        }

        Image(
            painterResource(drawableId),
            contentDescription = contentDescription,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillWidth
        )
        seenBadge()
    }
}
