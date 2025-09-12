/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import berlin.mfn.naturblick.leicht.data.SpeciesRepo

class SpeciesViewModelFactory(
    private val repo: SpeciesRepo
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SpeciesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SpeciesViewModel(repo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}