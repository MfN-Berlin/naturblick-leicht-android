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
    val gender: Gender,
    val description: String
)

val speciesList = listOf(
    SpeciesEntry(1, "Hummel", Gender.FEMININE, buildString {
        appendLine("Hummeln sind rund und dicht behaart.")
        appendLine("Sie haben zwei durchsichtige Flügel.")
        appendLine("Sie besuchen viele Blüten.")
        appendLine("Sie fliegen auch an kühlen Tagen.")
        appendLine("Es gibt viele verschiedene Hummeln.")
        appendLine("Hummeln sind Insekten.")
        append("Insekten haben sechs Beine.")
    }),
    SpeciesEntry(2, "Libelle", Gender.FEMININE, buildString {
        appendLine("Libellen haben vier durchsichtige Flügel.")
        appendLine("Sie haben einen langen Körper.")
        appendLine("Sie haben große Augen.")
        appendLine("Sie fliegen sehr schnell.")
        appendLine("Die Jungen leben im Wasser.")
        appendLine("Es gibt viele verschiedene Libellen.")
        appendLine("Libellen sind Insekten.")
        append("Insekten haben sechs Beine.")
    }),
    SpeciesEntry(3, "Schmetterling", Gender.MASCULINE, buildString {
        appendLine("Schmetterlinge haben vier Flügel.")
        appendLine("Sie trinken Nektar aus Blüten.")
        appendLine("Sie leben zuerst als Raupen.")
        appendLine("Später wird aus der Raupe der Schmetterling.")
        appendLine("Es gibt viele verschiedene Schmetterlinge.")
        appendLine("Sie können viele verschiedene Farben und Muster haben.")
        appendLine("Schmetterlinge sind Insekten.")
        append("Insekten haben sechs Beine.")
    }),
    SpeciesEntry(4, "Brennnessel", Gender.FEMININE, buildString {
        appendLine("Brennnesseln sind grüne Pflanzen.")
        appendLine("Sie haben gezackte Blätter.")
        appendLine("Sie können auf der Haut brennen.")
        appendLine("Es ist nicht gefährlich.")
        appendLine("Fasse sie trotzdem besser nicht an.")
        appendLine("Viele Raupen von Schmetterlingen fressen Brennnesseln.")
        append("Menschen nutzen die Blätter für Tee.")
    }),
    SpeciesEntry(5, "Distel", Gender.FEMININE,buildString {
        appendLine("Klee ist eine Pflanze.")
        appendLine("Er hat meist drei Blätter.")
        appendLine("Die Blüten sind weiß oder rosa.")
        appendLine("Es gibt meistens sehr viel Klee an einem Ort.")
        appendLine("Er gibt Nahrung für viele Hummeln.")
        appendLine("Viele Tiere fressen Klee.")
        append("Klee mit vier Blättern soll Glück bringen.")
    }),
    SpeciesEntry(6, "Klee", Gender.MASCULINE, buildString {
        appendLine("Disteln sind Pflanzen.")
        appendLine("Sie haben einen runden Blüten-Kopf.")
        appendLine("Er ist lila oder rosa.")
        appendLine("Die Blätter haben spitze Stacheln.")
        appendLine("Sie geben Nahrung für viele Hummeln und Schmetterlinge.")
        append("Vögel fressen die Samen.")
    }),
    SpeciesEntry(7, "Meise", Gender.FEMININE, buildString {
        appendLine("Der Ahorn ist ein Baum.")
        appendLine("Seine Blätter haben fünf Spitzen.")
        appendLine("Sie sehen fast wie eine Hand aus.")
        appendLine("Die Früchte haben zwei Flügel.")
        appendLine("Sie drehen sich beim Fallen durch die Luft.")
        appendLine("Im Herbst sind die Blätter gelb oder rot.")
        appendLine("Er gibt im Frühling vielen Insekten Nahrung.")
        append("Es gibt verschiedene Ahorn Bäume.")
    }),
    SpeciesEntry(8, "Ahorn", Gender.MASCULINE, buildString {
        appendLine("Meisen sind kleine Vögel.")
        appendLine("Sie hüpfen schnell durch Bäume und Sträucher.")
        appendLine("Sie können mit dem Kopf nach unten an Ästen hängen.")
        appendLine("Sie haben einen kurzen Schnabel.")
        append("Im Frühling füttern sie ihre Jungen mit Raupen.")
    })
)