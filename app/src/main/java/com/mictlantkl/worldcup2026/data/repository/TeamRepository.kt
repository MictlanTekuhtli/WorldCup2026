package com.mictlantkl.worldcup2026.data.repository

import com.mictlantkl.worldcup2026.data.model.SquadResponse
import com.mictlantkl.worldcup2026.data.model.TeamsResponse
import com.mictlantkl.worldcup2026.data.remote.RetrofitClient

class TeamRepository {
    private val api = RetrofitClient.apiService  // usa el cliente alternativo

    suspend fun getTeams(): Result<TeamsResponse> {
        return try {
            val response = api.getTeams()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getSquad(teamId: Int): Result<SquadResponse> {
        return try {
            val response = api.getSquad(teamId)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}