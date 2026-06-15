#include "Oscillator.h"
#include <cmath>

Oscillator::Oscillator() {}

void Oscillator::setSampleRate(float sampleRate) {
    mSampleRate = sampleRate;
    setFrequency(mFrequency.load());
}

void Oscillator::setFrequency(float frequency) {
    mFrequency.store(frequency);
    mPhaseIncrement.store(frequency / mSampleRate);
}

void Oscillator::setType(OscillatorType type) {
    mType = type;
}

float Oscillator::polyBlep(float t, float dt) {
    if (t < dt) {
        t /= dt;
        return t + t - t * t - 1.0f;
    } else if (t > 1.0f - dt) {
        t = (t - 1.0f) / dt;
        return t * t + t + t + 1.0f;
    }
    return 0.0f;
}

float Oscillator::process() {
    float inc = mPhaseIncrement.load();
    float value = 0.0f;
    
    if (mType == OscillatorType::SINE) {
        value = sinf(2.0f * (float)M_PI * mPhase);
    } else if (mType == OscillatorType::SAWTOOTH) {
        value = 2.0f * mPhase - 1.0f;
        value -= polyBlep(mPhase, inc);
    }
    
    mPhase += inc;
    if (mPhase >= 1.0f) {
        mPhase -= 1.0f;
    }
    
    return value;
}
