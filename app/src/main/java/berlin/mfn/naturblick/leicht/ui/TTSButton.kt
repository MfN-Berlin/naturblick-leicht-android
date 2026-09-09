/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.semantics
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

@Composable
fun TTSButton(text: String, ttsModel: TTSViewModel, modifier: Modifier = Modifier, alwaysShowFull: Boolean = false) {
    val ttsAvailable by ttsModel.available.collectAsState()
    val layoutConfig = LocalLayoutConfig.current
    Button(
        contentPadding = ButtonDefaults.MediumContentPadding,
        enabled = ttsAvailable,
        onClick = {
            ttsModel.speak(text)
        },
        modifier = modifier.semantics {
            hideFromAccessibility()
        }
    ) {
        Icon(
            painter = painterResource(R.drawable.speaker),
            contentDescription = null,
            modifier = Modifier.size(ButtonDefaults.MediumIconSize)
        )
        if (alwaysShowFull || layoutConfig.columns > 2) {
            Spacer(modifier = Modifier.width(ButtonDefaults.MediumIconSpacing))
            ButtonText("Vorlesen", modifier = Modifier.semantics {
                hideFromAccessibility()
            })
        }
    }
}