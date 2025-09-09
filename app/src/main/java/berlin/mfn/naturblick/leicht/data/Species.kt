/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

data class Species(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val isObserved: Boolean = false
)