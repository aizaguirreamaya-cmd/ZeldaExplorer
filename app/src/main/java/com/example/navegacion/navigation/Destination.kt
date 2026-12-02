
package com.example.navegacion.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Destination {

    @Serializable
    data object Home : Destination

    @Serializable
    data object Games : Destination

    @Serializable
    data object Characters : Destination

    @Serializable
    data object Dungeons : Destination

    @Serializable
    data class Detail(
        val itemId: String,
        val kind: String
    ) : Destination

    // Nuevas pantallas de Hyrule Compendium

    @Serializable
    data object Monsters : Destination

    @Serializable
    data object Equipment : Destination

    @Serializable
    data object Creatures : Destination

    @Serializable
    data object Materials : Destination

    @Serializable
    data object Treasure : Destination
}
