package com.example.navegacion.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GameDto(
    val id: String,
    val name: String,
    val description: String? = null,
    val developer: String? = null,
    val publisher: String? = null,
    @SerialName("released_date") val releasedDate: String? = null
)

@Serializable
data class GamesResponse(
    val success: Boolean = false,
    val count: Int = 0,
    val data: List<GameDto> = emptyList()
)

@Serializable
data class GameResponse(
    val success: Boolean = false,
    val data: GameDto
)
