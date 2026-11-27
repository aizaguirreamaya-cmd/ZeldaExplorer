package com.example.navegacion.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CharacterDto(
    val id: String,
    val name: String,
    val description: String? = null,
    val gender: String? = null,
    val race: String? = null,
    val appearances: List<String> = emptyList()
)

@Serializable
data class CharactersResponse(
    val success: Boolean = false,
    val count: Int = 0,
    val data: List<CharacterDto> = emptyList()
)

@Serializable
data class CharacterResponse(
    val success: Boolean = false,
    val data: CharacterDto
)
