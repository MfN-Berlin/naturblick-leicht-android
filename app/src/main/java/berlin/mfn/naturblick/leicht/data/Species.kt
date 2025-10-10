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
    val imageUrl: String,
    val recognize: String,
    val goodToKnow: String,
    val level: Int,
    val isObserved: Boolean = false
) {
    constructor(s: DbSpecies, isObserved: Boolean) : this(
        s.id,
        s.name,
        s.imageUrl,
        s.recognize,
        s.goodToKnow,
        s.level,
        isObserved
    )
}