
package com.example.navegacion.data.compendium

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class CompendiumResponse(
    val data: List<CompendiumItem> = emptyList()
)

@Serializable
data class CompendiumItem(
    val id: Int = 0,
    val name: String = "",
    val category: String = "",
    val description: String = "",
    val image: String = "",

    @SerialName("common_locations")
    val commonLocations: List<String>? = null,

    val drops: List<String>? = null,

    @SerialName("hearts_recovered")
    val heartsRecovered: Double? = null,

    @SerialName("cooking_effect")
    val cookingEffect: String? = null,

    val properties: EquipmentProperties? = null,

    val edible: Boolean? = null,
    val dlc: Boolean? = null
)

@Serializable
data class EquipmentProperties(
    val attack: Int? = null,
    val defense: Int? = null
)
