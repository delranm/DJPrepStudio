package com.michel.djprepstudio

import com.michel.djprepstudio.audio.AudioAnalyzer
import com.michel.djprepstudio.model.Track
import java.nio.file.Paths

fun main() {

    val analyzer = AudioAnalyzer(
        "C:\\Users\\mdelr\\AppData\\Local\\Microsoft\\WinGet\\Packages\\Gyan.FFmpeg_Microsoft.Winget.Source_8wekyb3d8bbwe\\ffmpeg-8.1.1-full_build\\bin\\ffmpeg.exe"
    )

    val track = Track(
        file = Paths.get(
            "Z:\\Media\\Music\\Musique pour la FETE\\Musique Francois 69 ANS\\Secondaire - Copie\\Sugar Hill Gang-Rapper's Delight.mp3"
        )
    )

    val result = analyzer.analyze(track)

    println(result)
}