/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.data.Species

enum class SpeciesImageType(val prefix: String) {
    AVATAR("avatar"),
    RECOGNIZE("recognize"),
    GOODTOKNOW("goodtoknow")
}

@Composable
fun SpeciesImage(species: Species, speciesImageType: SpeciesImageType, contentDescription: String? = null) {
    val context = LocalContext.current

    Box(
        modifier = Modifier,
        contentAlignment = Alignment.Center
    ) {
        val name = "${speciesImageType.prefix}_${species.id}"

        val drawableId = remember(name) {
            context.resources.getIdentifier(
                name,
                "drawable",
                context.packageName
            )
        }

        Image(painterResource(drawableId), contentDescription = contentDescription)
        if (species.isObserved) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Gesehen",
                tint = Color.Green,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(4.dp)
            )
        }
    }
}
