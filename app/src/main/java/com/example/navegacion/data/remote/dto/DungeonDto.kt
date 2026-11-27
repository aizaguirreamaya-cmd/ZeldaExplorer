package com.example.navegacion.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class DungeonDto(
    val id: String,
    val name: String,
    val description: String? = null,
    val appearances: List<String> = emptyList()
)

@Serializable
data class DungeonsResponse(
    val success: Boolean = false,
    val count: Int = 0,
    val data: List<DungeonDto> = emptyList()
)

@Serializable
data class DungeonResponse(
    val success: Boolean = false,
    val data: DungeonDto
)
