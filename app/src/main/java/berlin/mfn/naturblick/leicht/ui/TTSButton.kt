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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.ui.theme.buttonTextSize
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

@Composable
fun TTSButton(text: String, ttsModel: TTSViewModel) {
    val ttsAvailable by ttsModel.available.collectAsState()
    Button(
        contentPadding = ButtonDefaults.MediumContentPadding,
        enabled = ttsAvailable,
        onClick = {
            ttsModel.speak(text)
        }
    ) {
        Icon(
            painter = painterResource(R.drawable.speaker),
            contentDescription = "",
            modifier = Modifier.size(ButtonDefaults.MediumIconSize)
        )
        Spacer(modifier = Modifier.width(ButtonDefaults.MediumIconSpacing))
        Text("Vorlesen", fontSize = buttonTextSize)
    }
}