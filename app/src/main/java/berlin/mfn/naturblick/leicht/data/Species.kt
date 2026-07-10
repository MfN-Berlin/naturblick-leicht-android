/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import berlin.mfn.naturblick.leicht.data.room.DbSpecies
import kotlinx.serialization.Serializable
import kotlinx.datetime.LocalDate

@Serializable
data class Species(
    val id: Int,
    val name: String,
    val description: String,
    val location: String,
    val initiallyVisible: Boolean,
    val observedAt: LocalDate?
) {
    constructor(s: DbSpecies, observation: Observation?) : this(
        s.id,
        s.name,
        s.description,
        s.location,
        s.initiallyVisible == 1,
        observation?.date
    )

    val isObserved get() = observedAt != null


}