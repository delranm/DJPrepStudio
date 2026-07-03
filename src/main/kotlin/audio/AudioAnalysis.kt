package com.michel.djprepstudio.audio

data class AudioAnalysis(

    val introSilenceMs: Long = 0,
    val outroSilenceMs: Long = 0,

    val introThresholdDb: Int = -40,
    val outroThresholdDb: Int = -40,

    val hasIntroSilence: Boolean = false,
    val hasOutroSilence: Boolean = false,

    val recommendation: String = "No recommendation"
)