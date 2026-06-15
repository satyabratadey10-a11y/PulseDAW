cmake_minimum_required(VERSION 3.22.1)

project("pulsedaw")

add_library(
        pulsedaw
        SHARED
        JniBridge.cpp
        AudioEngine.cpp
        Oscillator.cpp
)

find_library(
        log-lib
        log
)

find_library(
        aaudio-lib
        aaudio
)

target_link_libraries(
        pulsedaw
        ${log-lib}
        ${aaudio-lib}
)
