package com.example.navegacion.data.repository

import com.example.navegacion.data.remote.client.ApiClient
import com.example.navegacion.data.remote.dto.*
import com.example.navegacion.data.remote.service.ZeldaService

/** La interfaz no conoce Retrofit: consulta todos los datos mediante este repositorio. */
class ZeldaRepository(
    private val service: ZeldaService = ApiClient.retrofit.create(ZeldaService::class.java)
) {
    suspend fun getGames(): List<GameDto> = service.getGames().let {
        check(it.success) { "La API no devolvió juegos." }; it.data
    }
    suspend fun getGame(id: String): GameDto = service.getGame(id).let {
        check(it.success) { "El juego no está disponible." }; it.data
    }
    suspend fun getCharacters(): List<CharacterDto> = service.getCharacters().let {
        check(it.success) { "La API no devolvió personajes." }; it.data
    }
    suspend fun getCharacter(id: String): CharacterDto = service.getCharacter(id).let {
        check(it.success) { "El personaje no está disponible." }; it.data
    }
    suspend fun getDungeons(): List<DungeonDto> = service.getDungeons().let {
        check(it.success) { "La API no devolvió mazmorras." }; it.data
    }
    suspend fun getDungeon(id: String): DungeonDto = service.getDungeon(id).let {
        check(it.success) { "La mazmorra no está disponible." }; it.data
    }
}
