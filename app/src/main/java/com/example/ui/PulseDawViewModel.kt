package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.audio.AudioEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class OverlayState { NONE, PIANO_ROLL, MIXER, BROWSER, INSTRUMENT }

class PulseDawViewModel : ViewModel() {
    private val audioEngine = AudioEngine()

    private val _overlayState = MutableStateFlow(OverlayState.NONE)
    val overlayState: StateFlow<OverlayState> = _overlayState.asStateFlow()

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _bpm = MutableStateFlow(130)
    val bpm: StateFlow<Int> = _bpm.asStateFlow()

    init {
        audioEngine.startEngine()
        audioEngine.setCutoff(10000f) // Initial nice cutoff
    }

    override fun onCleared() {
        super.onCleared()
        audioEngine.stopEngine()
    }

    fun setOverlayState(state: OverlayState) {
        _overlayState.value = state
    }

    fun togglePlayback() {
        _isPlaying.value = !_isPlaying.value
    }
    
    fun stopPlayback() {
        _isPlaying.value = false
    }

    fun setFrequency(freq: Float) {
        audioEngine.setFrequency(freq)
    }
}
