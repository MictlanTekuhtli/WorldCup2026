package com.mictlantkl.worldcup2026.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mictlantkl.worldcup2026.data.model.Player
import com.mictlantkl.worldcup2026.data.model.TeamInfo
import com.mictlantkl.worldcup2026.data.repository.TeamRepository
import kotlinx.coroutines.launch

class SquadViewModel : ViewModel() {
    private val repository = TeamRepository()

    private val _players = MutableLiveData<List<Player>>()
    val players: LiveData<List<Player>> = _players

    private val _teamInfo = MutableLiveData<TeamInfo>()
    val teamInfo: LiveData<TeamInfo> = _teamInfo

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    fun fetchSquad(teamId: Int) {
        viewModelScope.launch {
            _loading.value = true
            val result = repository.getSquad(teamId)
            result.onSuccess { response ->
                if (response.squadEntries.isNotEmpty()) {
                    val entry = response.squadEntries[0]
                    _teamInfo.value = entry.team
                    _players.value = entry.players
                } else {
                    _error.value = "No s encontraron jugadores"
                }
            }.onFailure { exception ->
                _error.value = exception.message ?: "Error desconocido"
            }
            _loading.value = false
        }
    }
}