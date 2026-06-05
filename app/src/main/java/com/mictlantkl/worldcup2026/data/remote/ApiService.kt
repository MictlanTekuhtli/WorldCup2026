package com.mictlantkl.worldcup2026.data.remote

import com.mictlantkl.worldcup2026.data.model.SquadResponse
import com.mictlantkl.worldcup2026.data.model.TeamsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    // Lista de 48 equipos (endpoint alternativo)
    @GET("teams2026.php")
    suspend fun getTeams(
        @Query("league") league: Int = 1,
        @Query("season") season: Int = 2026
    ): TeamsResponse

    // Plantilla de jugadores (endpoint alternativo, siempre devuelve México)
    @GET("squads.php")
    suspend fun getSquad(
        @Query("team") teamId: Int
    ): SquadResponse
}

/* end point oficial
interface ApiService {
    // Endpoint oficial de equipos
    @GET("teams")
    suspend fun getTeams(
        @Query("league") league: Int,
        @Query("season") season: Int
    ): TeamsResponse

    // Endpoint oficial de plantilla
    @GET("players/squads")
    suspend fun getSquad(
        @Query("team") teamId: Int
    ): SquadResponse
}
*/
