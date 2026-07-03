/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import berlin.mfn.naturblick.leicht.data.fieldbook.FieldbookDb

class FieldbookViewModel(app: Application) : AndroidViewModel(app) {
    val observations = FieldbookDb.db(app).fieldbook().getObservations()
}