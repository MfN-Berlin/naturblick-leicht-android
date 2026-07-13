/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

data class SpeciesEntry(
    val id: Int,
    val name: String,
    val article: String,
    )

val speciesList = listOf(
    SpeciesEntry(1, "Hummel", "die"),
    SpeciesEntry(2, "Libelle", "die"),
    SpeciesEntry(3, "Schmetterling", "den"),
    SpeciesEntry(4, "Brennnessel", "die"),
    SpeciesEntry(5, "Distel", "die"),
    SpeciesEntry(6, "Klee", "den"),
    SpeciesEntry(7, "Meise", "die"),
    SpeciesEntry(8, "Ahorn", "den")
)