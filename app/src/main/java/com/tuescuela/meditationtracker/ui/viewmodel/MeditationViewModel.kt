package com.tuescuela.meditationtracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuescuela.meditationtracker.data.database.MeditationSession
import com.tuescuela.meditationtracker.data.database.SessionType
import com.tuescuela.meditationtracker.data.repository.MeditationRepository
import com.tuescuela.meditationtracker.data.repository.SessionStatistics
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MeditationViewModel(
    private val repository: MeditationRepository
) : ViewModel() {

    val allSessions: StateFlow<List<MeditationSession>> = repository.allSessions
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val weeklySessions: StateFlow<List<MeditationSession>> = repository.getWeeklySessions()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val pieChartData = repository.getPieChartData(30)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val barChartData = repository.getBarChartData(7)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _statistics = MutableStateFlow<SessionStatistics?>(null)
    val statistics: StateFlow<SessionStatistics?> = _statistics.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    init {
        calculateStatistics()
    }

    fun insertSession(
        type: SessionType,
        duration: Int,
        mood: Int,
        notes: String = ""
    ) {
        if (duration <= 0) {
            _message.value = "La duración debe ser mayor a 0"
            return
        }

        if (mood !in 1..5) {
            _message.value = "El estado de ánimo debe estar entre 1 y 5"
            return
        }

        viewModelScope.launch {
            try {
                _isLoading.value = true

                val session = MeditationSession(
                    type = type,
                    durationMinutes = duration,
                    mood = mood,
                    notes = notes
                )

                val id = repository.insertSession(session)

                _message.value = "✓ Sesión guardada exitosamente"
                calculateStatistics()

            } catch (e: Exception) {
                _message.value = "Error al guardar: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun deleteSession(session: MeditationSession) {
        viewModelScope.launch {
            try {
                repository.deleteSession(session)
                _message.value = "Sesión eliminada"
                calculateStatistics()
            } catch (e: Exception) {
                _message.value = "Error al eliminar: ${e.message}"
            }
        }
    }

    private fun calculateStatistics() {
        viewModelScope.launch {
            weeklySessions.value.let { sessions ->
                if (sessions.isNotEmpty()) {
                    _statistics.value = repository.getStatistics(sessions)
                }
            }
        }
    }

    fun clearMessage() {
        _message.value = null
    }

    fun getSessionsByType(type: SessionType): Flow<List<MeditationSession>> {
        return repository.getSessionsByType(type)
    }
}