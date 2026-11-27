package com.example.navegacion.data.remote.service

import com.example.navegacion.data.remote.dto.*
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/** Seis endpoints documentados por la Zelda API. */
interface ZeldaService {
    @GET("games")
    suspend fun getGames(@Query("limit") limit: Int = 50): GamesResponse

    @GET("games/{id}")
    suspend fun getGame(@Path("id") id: String): GameResponse

    @GET("characters")
    suspend fun getCharacters(@Query("limit") limit: Int = 50): CharactersResponse

    @GET("characters/{id}")
    suspend fun getCharacter(@Path("id") id: String): CharacterResponse

    @GET("dungeons")
    suspend fun getDungeons(@Query("limit") limit: Int = 50): DungeonsResponse

    @GET("dungeons/{id}")
    suspend fun getDungeon(@Path("id") id: String): DungeonResponse
}
