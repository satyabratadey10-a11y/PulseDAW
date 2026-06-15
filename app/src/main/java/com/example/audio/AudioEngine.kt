package com.example.audio

class AudioEngine {
    init {
        System.loadLibrary("pulsedaw")
    }

    external fun startEngine(): Boolean
    external fun stopEngine()
    external fun setCutoff(cutoff: Float)
    external fun setResonance(resonance: Float)
    external fun setFrequency(frequency: Float)
}
