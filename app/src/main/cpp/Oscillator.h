#ifndef OSCILLATOR_H
#define OSCILLATOR_H

#include <atomic>

enum class OscillatorType {
    SINE,
    SAWTOOTH
};

class Oscillator {
public:
    Oscillator();
    void setSampleRate(float sampleRate);
    void setFrequency(float frequency);
    void setType(OscillatorType type);
    float process();

private:
    float mSampleRate = 48000.0f;
    std::atomic<float> mFrequency{440.0f};
    std::atomic<float> mPhaseIncrement{0.0f};
    float mPhase = 0.0f;
    OscillatorType mType = OscillatorType::SINE;
    
    // PolyBLEP variables for aliasing-free sawtooth
    float polyBlep(float t, float dt);
};

#endif // OSCILLATOR_H
