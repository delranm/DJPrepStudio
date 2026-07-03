package com.michel.djprepstudio.audio

data class AudioAnalysis(

    val introSilence: Double? = null,
    val outroSilence: Double? = null,
    val fadeIn: Double? = null,
    val fadeOut: Double? = null,
    val recommendation: String = ""

)