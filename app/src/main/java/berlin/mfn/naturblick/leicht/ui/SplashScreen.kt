/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.logoSize
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

val headline = "Schön, dass du da bist."
val body = buildAnnotatedString {
    withStyle(
        style = SpanStyle(fontWeight = FontWeight.Black)
    ) {
        append("Entdecke ")
    }
    appendLine("Tiere und Pflanzen in deiner Umgebung.")
    appendLine("Wenn du ein Tier oder eine Pflanze entdeckt hast,")
    append("wird sie im ")
    withStyle(
        style = SpanStyle(fontWeight = FontWeight.Black)
    ) {
        append("Natur-Buch ")
    }
    append("gespeichert.")
}
val tts = buildString {
    appendLine(headline)
    appendLine(body)
    append("Drücke auf den grünen Knopf und starte deine Entdeckung.")
}


@Composable
fun SplashScreen(
    ttsModel: TTSViewModel,
    toEntd: () -> Unit,
    toPrivacy: () -> Unit,
    toCopyright: () -> Unit,
    toAccessibility: () -> Unit
) {
    val orientation = LocalConfiguration.current.orientation
    val layoutConfig = LocalLayoutConfig.current
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .verticalScroll(rememberScrollState())
    ) {
        Box {
            Image(
                painter = painterResource(id = if (orientation == ORIENTATION_LANDSCAPE) R.drawable.libelle_4_1 else R.drawable.libelle_pan),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.FillWidth
            )
            FlowRow(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = layoutConfig.edgePadding)
                    .statusBarsPadding()
                    .padding(top = layoutConfig.defaultPadding)
                    .align(Alignment.TopCenter)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_museum_logo),
                    contentDescription = null,
                    modifier = Modifier
                        .height(logoSize)
                )
                TTSButton(tts, ttsModel, alwaysShowFull = true)
            }
        }
        Spacer(modifier = Modifier.height(layoutConfig.defaultPadding))
        Column(
            modifier = Modifier
                .padding(
                    horizontal = layoutConfig.edgePadding,
                    vertical = layoutConfig.defaultPadding
                ),
            verticalArrangement = Arrangement.spacedBy(layoutConfig.halfPadding)
        ) {
            Headline(text = headline)
            BodyText(text = body)
            IconButton(
                "Starte deine Entdeckung",
                R.drawable.bird24,
                onClick = toEntd,
                colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
            )

            BodyText(text = buildAnnotatedString {
                appendLine("Hier kannst du die Jahreszeit festlegen.")
                appendLine("Das ändert die Auswahl der Entdeckungen.")
                appendLine("Zur Zeit ist Sommer eingestellt.")
            })
        }
        Spacer(
            modifier = Modifier
                .height(layoutConfig.defaultPadding)
                .weight(1f)
        )

        FlowRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = layoutConfig.edgePadding
                ),
            horizontalArrangement = Arrangement.Center
        ) {
            TextButton(
                onClick = (toCopyright)
            ) {
                Text("Impressum")
            }
            TextButton(
                toPrivacy
            ) {
                Text("Datenschutz")
            }
            TextButton(
                toAccessibility
            ) {
                Text("Barriere-Freiheit")
            }
        }
    }
}