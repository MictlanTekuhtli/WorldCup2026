package com.mictlantkl.worldcup2026.data.model

import com.google.gson.annotations.SerializedName

data class SquadResponse(
    @SerializedName("response") val squadEntries: List<SquadEntry>
)

data class SquadEntry(
    @SerializedName("team") val team: TeamInfo,
    @SerializedName("players") val players: List<Player>
)

data class Player(
    val id: Int,
    val name: String,
    val age: Int?,
    val number: Int?,
    val position: String?,
    val photo: String?
)