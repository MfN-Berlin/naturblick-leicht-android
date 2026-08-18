/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

import androidx.annotation.DrawableRes
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import kotlinx.datetime.LocalDateTime
import kotlinx.serialization.Serializable
import java.util.Locale

@Serializable
data class Species(
    val id: Int,
    val name: String,
    val description: String,
    val tip: String,
    val article: String,
    val articleAccusative: String,
    val indefiniteArticle: String,
    val indefiniteArticleAccusative: String,
    @DrawableRes val imageSq: Int,
    @DrawableRes val imagePan: Int,
    val imageLicense: String,
    val imageAuthor: String,
    val imageUrl: String,
    val authorUrl: String?,
    val observedAt: LocalDateTime?,
    val audioAssetUri: String?,
    val audioAssetName: String?
) {
    constructor(entry: SpeciesEntry, observation: Observation?) : this(
        entry.id,
        entry.name,
        entry.description,
        entry.tip,
        entry.gender.nominative,
        entry.gender.accusative,
        entry.gender.indefiniteNominative,
        entry.gender.indefiniteAccusative,
        entry.imageResourceIdSq,
        entry.imageResourceIdPan,
        "CC BY-SA 3.0",
        "Sputniktilt",
        "https://commons.wikimedia.org/wiki/File:Bombus_hypnorum_Zurich_2014_3.jpg",
        "https://commons.wikimedia.org/wiki/User:Sputniktilt",
        observation?.date,
        entry.audioAsset?.uri.toString(),
        entry.audioAsset?.name,
    )

    val isObserved get() = observedAt != null
}

fun String.capitalized(): String =
    replaceFirstChar {
        if (it.isLowerCase()) it.titlecase(Locale.GERMAN)
        else it.toString()
    }