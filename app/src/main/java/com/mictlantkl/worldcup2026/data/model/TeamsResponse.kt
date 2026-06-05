package com.mictlantkl.worldcup2026.data.model

import com.google.gson.annotations.SerializedName

data class TeamsResponse(
    @SerializedName("response") val teams: List<TeamWrapper>
)

data class TeamWrapper(
    @SerializedName("team") val team: TeamInfo,
    @SerializedName("venue") val venue: VenueInfo?
)

data class TeamInfo(
    val id: Int,
    val name: String,
    val code: String?,
    val country: String?,
    val founded: Int?,
    val national: Boolean?,
    val logo: String?      // URL de la bandera
)

data class VenueInfo(
    val name: String?,
    val city: String?,
    val capacity: Int?
)