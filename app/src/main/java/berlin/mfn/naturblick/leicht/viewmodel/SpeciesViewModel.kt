/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.data.SpeciesRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SpeciesViewModel(
    private val repo: SpeciesRepo
) : ViewModel() {

    private val _species = MutableStateFlow<List<Species>>(emptyList())
    val species: StateFlow<List<Species>> = _species.asStateFlow()

    fun loadSpecies() {
        viewModelScope.launch {
            _species.value = repo.getSpecies()
        }
    }

    fun setObserved(speciesId: Int, isObserved: Boolean) {
        viewModelScope.launch {
            repo.setObserved(speciesId, isObserved)
            _species.value = repo.getSpecies()
        }
    }
}