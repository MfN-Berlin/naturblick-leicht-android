/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import berlin.mfn.naturblick.leicht.ui.theme.white


@Composable
fun IconButton(
    text: String,
    resourceId: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colors: ButtonColors = ButtonDefaults.buttonColors()
) {
    Button(
        contentPadding = ButtonDefaults.MediumContentPadding,
        colors = colors,
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            painter = painterResource(resourceId),
            contentDescription = null,
            modifier = Modifier.size(ButtonDefaults.MediumIconSize)
        )
        Spacer(modifier = Modifier.width(ButtonDefaults.MediumIconSpacing))
        ButtonText(text)
    }
}