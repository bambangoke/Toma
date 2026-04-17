package com.beokemedia.toma

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class TimerMode(val durationMinutes: Long) {
    FOCUS(25),
    SHORT_BREAK(5),
    LONG_BREAK(15)
}

data class TimerUiState(
    val remainingTimeSeconds: Long = TimerMode.FOCUS.durationMinutes * 60,
    val totalTimeSeconds: Long = TimerMode.FOCUS.durationMinutes * 60,
    val isRunning: Boolean = false,
    val currentMode: TimerMode = TimerMode.FOCUS,
    val isFinished: Boolean = false
)

class TimerViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TimerUiState())
    val uiState: StateFlow<TimerUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    fun setMode(mode: TimerMode) {
        stopTimer()
        _uiState.update {
            it.copy(
                currentMode = mode,
                remainingTimeSeconds = mode.durationMinutes * 60,
                totalTimeSeconds = mode.durationMinutes * 60,
                isRunning = false,
                isFinished = false
            )
        }
    }

    fun toggleTimer() {
        if (_uiState.value.isRunning) {
            pauseTimer()
        } else {
            startTimer()
        }
    }

    private fun startTimer() {
        if (_uiState.value.isFinished) {
            resetTimer()
        }
        
        _uiState.update { it.copy(isRunning = true) }
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_uiState.value.remainingTimeSeconds > 0) {
                delay(1000)
                _uiState.update { 
                    it.copy(remainingTimeSeconds = it.remainingTimeSeconds - 1)
                }
            }
            onTimerFinished()
        }
    }

    private fun pauseTimer() {
        timerJob?.cancel()
        _uiState.update { it.copy(isRunning = false) }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        _uiState.update { it.copy(isRunning = false) }
    }

    fun resetTimer() {
        stopTimer()
        val mode = _uiState.value.currentMode
        _uiState.update {
            it.copy(
                remainingTimeSeconds = mode.durationMinutes * 60,
                isRunning = false,
                isFinished = false
            )
        }
    }

    private fun onTimerFinished() {
        _uiState.update { 
            it.copy(
                isRunning = false, 
                isFinished = true,
                remainingTimeSeconds = 0
            ) 
        }
    }
    
    fun resetFinishedState() {
        _uiState.update { it.copy(isFinished = false) }
    }
}
