#ifndef AUDIO_ENGINE_H
#define AUDIO_ENGINE_H

#include <aaudio/AAudio.h>
#include <atomic>
#include <vector>
#include "Oscillator.h"

class AudioEngine {
public:
    AudioEngine();
    ~AudioEngine();

    bool start();
    void stop();
    void setCutoff(float cutoff);
    void setResonance(float resonance);
    void setFrequency(float frequency);
    
    // Engine callback for AAudio
    aaudio_data_callback_result_t dataCallback(AAudioStream *stream, void *audioData, int32_t numFrames);
    void errorCallback(AAudioStream *stream, aaudio_result_t error);

private:
    AAudioStream* mStream = nullptr;
    std::atomic<float> mCutoff{1000.0f};
    std::atomic<float> mResonance{0.5f};
    
    Oscillator mOscillator;
};

#endif // AUDIO_ENGINE_H
