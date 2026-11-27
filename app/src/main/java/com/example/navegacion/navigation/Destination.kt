package com.example.navegacion.navigation

import kotlinx.serialization.Serializable

/** Mantiene navegación con rutas tipadas, igual que el avance de la práctica. */
@Serializable
sealed interface Destination {
    @Serializable data object Home : Destination
    @Serializable data object Games : Destination
    @Serializable data object Characters : Destination
    @Serializable data object Dungeons : Destination
    @Serializable data class Detail(val itemId: String, val kind: String) : Destination
}
