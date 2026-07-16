/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

enum class Gender(val nominative: String, val accusative: String) {
    MASCULINE("der", "den"),
    FEMININE("die", "die"),
    NEUTER("das", "das")
}

data class SpeciesEntry(
    val id: Int,
    val name: String,
    val gender: Gender
)

val speciesList = listOf(
    SpeciesEntry(1, "Hummel", Gender.FEMININE),
    SpeciesEntry(2, "Libelle", Gender.FEMININE),
    SpeciesEntry(3, "Schmetterling", Gender.MASCULINE),
    SpeciesEntry(4, "Brennnessel", Gender.FEMININE),
    SpeciesEntry(5, "Distel", Gender.FEMININE),
    SpeciesEntry(6, "Klee", Gender.MASCULINE),
    SpeciesEntry(7, "Meise", Gender.FEMININE),
    SpeciesEntry(8, "Ahorn", Gender.MASCULINE)
)