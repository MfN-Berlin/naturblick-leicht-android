/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

import berlin.mfn.naturblick.leicht.data.room.DbSpecies
import kotlinx.serialization.Serializable

@Serializable
data class Species(
    val id: Int,
    val name: String,
    val description: String,
    val location: String,
    val initiallyVisible: Boolean,
    val isObserved: Boolean = false
) {
    constructor(s: DbSpecies, isObserved: Boolean) : this(
        s.id,
        s.name,
        s.description,
        s.location,
        s.initiallyVisible == 1,
        isObserved
    )
}