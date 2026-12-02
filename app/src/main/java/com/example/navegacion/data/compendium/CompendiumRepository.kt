
package com.example.navegacion.data.compendium

class CompendiumRepository {

    private val service: CompendiumService =
        CompendiumClient.retrofit.create(
            CompendiumService::class.java
        )

    suspend fun getMonsters(): List<CompendiumItem> {
        return service.getMonsters().data
    }

    suspend fun getEquipment(): List<CompendiumItem> {
        return service.getEquipment().data
    }

    suspend fun getCreatures(): List<CompendiumItem> {
        return service.getCreatures().data
    }

    suspend fun getMaterials(): List<CompendiumItem> {
        return service.getMaterials().data
    }

    suspend fun getTreasure(): List<CompendiumItem> {
        return service.getTreasure().data
    }
}
