/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

import android.net.Uri
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.AnnotatedString
import berlin.mfn.naturblick.leicht.Season

// Alle Tonaufnahmen stammen aus dem Tierstimmenarchiv
const val AUDIO_SOURCE_URL = "https://suche.tierstimmenarchiv.de"

data class AudioAsset(
    val uri: Uri,
    val name: String,
    val license: String,
    val author: String,
    val caption: String
) {
    val copyright: Copyright
        get() = Copyright(license, author, AUDIO_SOURCE_URL, null)
}

enum class Gender(
    val nominative: String,
    val accusative: String,
    val indefiniteAccusative: String
) {
    MASCULINE("der", "den", "einen"),
    FEMININE("die", "die", "eine"),
    NEUTRUM("das", "das", "ein")
}

data class Copyright(
    val license: String,
    val author: String,
    val url: String,
    val authorUrl: String?
)

data class SpeciesImage(
    val resourceId: Int,
    val license: String,
    val author: String,
    val url: Uri,
    val authorUrl: Uri?,
    val caption: String? = null,
    val alignment: Alignment = Alignment.Center
) {
    val copyright: Copyright
        get() = Copyright(
            license,
            author,
            url.toString(),
            authorUrl?.toString()
        )
}

data class SpeciesEntry(
    val id: Int,
    val name: String,
    val gender: Gender,
    val description: List<AnnotatedString>,
    val tip: List<String>,
    val imageResourceIdSq: Int,
    val images: List<SpeciesImage>,
    val audioAsset: AudioAsset? = null,
    val season: Season,
    val isDifficult: Boolean = false
) {
    val article = gender.nominative
    val articleAccusative = gender.accusative
    val indefiniteArticleAccusative = gender.indefiniteAccusative
}
