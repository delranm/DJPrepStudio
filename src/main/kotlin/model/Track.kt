package com.michel.djprepstudio.model

import java.nio.file.Path

data class Track(

    val file: Path,

    val artist: String = "",

    val title: String = "",

    val album: String = "",

    val genre: String = "",

    val year: String = "",

    val duration: Long = 0,

    val bitRate: Int = 0,

    val sampleRate: Int = 0


)