/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

import androidx.annotation.DrawableRes
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class Species(
    val id: Int,
    val name: String,
    val description: String,
    val tip: String,
    val article: String,
    val articleAccusative: String,
    @DrawableRes val image: Int,
    val imageLicense: String,
    val imageAuthor: String,
    val imageUrl: String,
    val authorUrl: String?,
    val observedAt: LocalDate?
) {

    constructor(entry: SpeciesEntry, observation: Observation?) : this(
        entry.id,
        entry.name,
        "Beschreibung kommt hier.\nMaximal vier Zeilen.\nHier ist mehr text,\nund noch was wichtiges.",
        "Tip kommt hier.\nMaximal zwei Zeilen.",
        entry.gender.nominative,
        entry.gender.accusative,
        R.drawable.bumblebee,
        "CC BY-SA 3.0",
        "Sputniktilt",
        "https://commons.wikimedia.org/wiki/File:Bombus_hypnorum_Zurich_2014_3.jpg",
        "https://commons.wikimedia.org/wiki/User:Sputniktilt",
        observation?.date
    )

    val isObserved get() = observedAt != null
}
