#include <jni.h>
#include "AudioEngine.h"

AudioEngine* engine = nullptr;

extern "C" JNIEXPORT jboolean JNICALL
Java_com_example_audio_AudioEngine_startEngine(JNIEnv* env, jobject /* this */) {
    if (engine == nullptr) {
        engine = new AudioEngine();
    }
    return engine->start();
}

extern "C" JNIEXPORT void JNICALL
Java_com_example_audio_AudioEngine_stopEngine(JNIEnv* env, jobject /* this */) {
    if (engine != nullptr) {
        engine->stop();
        delete engine;
        engine = nullptr;
    }
}

extern "C" JNIEXPORT void JNICALL
Java_com_example_audio_AudioEngine_setCutoff(JNIEnv* env, jobject /* this */, jfloat cutoff) {
    if (engine != nullptr) {
        engine->setCutoff(cutoff);
    }
}

extern "C" JNIEXPORT void JNICALL
Java_com_example_audio_AudioEngine_setResonance(JNIEnv* env, jobject /* this */, jfloat resonance) {
    if (engine != nullptr) {
        engine->setResonance(resonance);
    }
}

extern "C" JNIEXPORT void JNICALL
Java_com_example_audio_AudioEngine_setFrequency(JNIEnv* env, jobject /* this */, jfloat frequency) {
    if (engine != nullptr) {
        engine->setFrequency(frequency);
    }
}
