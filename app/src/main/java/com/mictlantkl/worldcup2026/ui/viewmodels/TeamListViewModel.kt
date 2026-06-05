package com.mictlantkl.worldcup2026.ui.viewmodels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mictlantkl.worldcup2026.data.model.TeamWrapper
import com.mictlantkl.worldcup2026.data.repository.TeamRepository
import kotlinx.coroutines.launch

class TeamListViewModel : ViewModel() {
    private val repository = TeamRepository()

    private val _teams = MutableLiveData<List<TeamWrapper>>()
    val teams: LiveData<List<TeamWrapper>> = _teams

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    fun fetchTeams() {
        viewModelScope.launch {
            _loading.value = true
            Log.d("TeamListVM", "Iniciando fetchTeams()")
            val result = repository.getTeams()
            result.onSuccess { response ->
                Log.d("TeamListVM", "Equipos recibidos: ${response.teams.size}")
                _teams.value = response.teams
            }.onFailure { exception ->
                Log.e("TeamListVM", "Error: ${exception.message}", exception)
                _error.value = exception.message ?: "Error desconocido"
            }
            _loading.value = false
        }
    }
}