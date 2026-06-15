#include "AudioEngine.h"
#include <android/log.h>
#include <cmath>

#define TAG "AudioEngine"
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, TAG, __VA_ARGS__)
#define LOGD(...) __android_log_print(ANDROID_LOG_DEBUG, TAG, __VA_ARGS__)

// AAudio callbacks
aaudio_data_callback_result_t aaudioDataCallback(AAudioStream *stream, void *userData, void *audioData, int32_t numFrames) {
    auto *engine = static_cast<AudioEngine *>(userData);
    return engine->dataCallback(stream, audioData, numFrames);
}

void aaudioErrorCallback(AAudioStream *stream, void *userData, aaudio_result_t error) {
    auto *engine = static_cast<AudioEngine *>(userData);
    engine->errorCallback(stream, error);
}

AudioEngine::AudioEngine() {
    mOscillator.setType(OscillatorType::SAWTOOTH);
}

AudioEngine::~AudioEngine() {
    stop();
}

bool AudioEngine::start() {
    AAudioStreamBuilder *builder;
    aaudio_result_t result = AAudio_createStreamBuilder(&builder);
    if (result != AAUDIO_OK) {
        LOGE("Error creating stream builder: %s", AAudio_convertResultToText(result));
        return false;
    }

    AAudioStreamBuilder_setFormat(builder, AAUDIO_FORMAT_PCM_FLOAT);
    AAudioStreamBuilder_setChannelCount(builder, 2); // Stereo
    AAudioStreamBuilder_setPerformanceMode(builder, AAUDIO_PERFORMANCE_MODE_LOW_LATENCY);
    AAudioStreamBuilder_setDataCallback(builder, aaudioDataCallback, this);
    AAudioStreamBuilder_setErrorCallback(builder, aaudioErrorCallback, this);

    result = AAudioStreamBuilder_openStream(builder, &mStream);
    if (result != AAUDIO_OK) {
        LOGE("Error opening stream: %s", AAudio_convertResultToText(result));
        AAudioStreamBuilder_delete(builder);
        return false;
    }

    AAudioStreamBuilder_delete(builder);

    int32_t sampleRate = AAudioStream_getSampleRate(mStream);
    mOscillator.setSampleRate((float)sampleRate);

    result = AAudioStream_requestStart(mStream);
    if (result != AAUDIO_OK) {
        LOGE("Error starting stream: %s", AAudio_convertResultToText(result));
        return false;
    }

    LOGD("AudioEngine started successfully");
    return true;
}

void AudioEngine::stop() {
    if (mStream != nullptr) {
        AAudioStream_requestStop(mStream);
        AAudioStream_close(mStream);
        mStream = nullptr;
    }
}

void AudioEngine::setCutoff(float cutoff) {
    mCutoff = cutoff;
}

void AudioEngine::setResonance(float resonance) {
    mResonance = resonance;
}

void AudioEngine::setFrequency(float frequency) {
    mOscillator.setFrequency(frequency);
}

aaudio_data_callback_result_t AudioEngine::dataCallback(AAudioStream *stream, void *audioData, int32_t numFrames) {
    auto *floatData = static_cast<float *>(audioData);
    
    // Very simple tone generation for testing
    // To match DAW vibe, we'll output a simple sine wave modulated by cutoff just for something to hear
    float currentCutoff = mCutoff.load(); // Dummy usage for now
    float amp = currentCutoff / 20000.0f; 

    for (int i = 0; i < numFrames; ++i) {
        float sample = mOscillator.process() * 0.2f * amp;

        // Output to L and R channels
        floatData[i * 2] = sample;
        floatData[i * 2 + 1] = sample;
    }

    return AAUDIO_CALLBACK_RESULT_CONTINUE;
}

void AudioEngine::errorCallback(AAudioStream *stream, aaudio_result_t error) {
    LOGE("AAudio Error: %s", AAudio_convertResultToText(error));
}
