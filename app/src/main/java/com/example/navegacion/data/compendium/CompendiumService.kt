
package com.example.navegacion.data.compendium

import retrofit2.http.GET

interface CompendiumService {

    @GET("compendium/category/monsters")
    suspend fun getMonsters(): CompendiumResponse

    @GET("compendium/category/equipment")
    suspend fun getEquipment(): CompendiumResponse

    @GET("compendium/category/creatures")
    suspend fun getCreatures(): CompendiumResponse

    @GET("compendium/category/materials")
    suspend fun getMaterials(): CompendiumResponse

    @GET("compendium/category/treasure")
    suspend fun getTreasure(): CompendiumResponse
}
