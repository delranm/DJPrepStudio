package com.michel.djprepstudio.audio

import com.michel.djprepstudio.model.Track
import java.io.BufferedReader
import java.io.InputStreamReader

class AudioAnalyzer(
    private val ffmpegExecutable: String
) {

    fun analyze(track: Track): AudioAnalysis {

        val command = listOf(
            ffmpegExecutable,
            "-i", track.file.toString(),
            "-af", "silencedetect=noise=-40dB:d=0.5",
            "-f", "null",
            "-"
        )

        val process = ProcessBuilder(command)
            .redirectErrorStream(false)
            .start()

        val stderr = BufferedReader(
            InputStreamReader(process.errorStream)
        )

        var intro: Long = 0
        var outro: Long = 0

        var mediaDuration = 0.0

        val silenceStarts = mutableListOf<Double>()
        val silenceEnds = mutableListOf<Double>()

        stderr.forEachLine { line ->

            if ("Duration:" in line) {

                val durationText = line
                    .substringAfter("Duration:")
                    .substringBefore(",")
                    .trim()

                val parts = durationText.split(":")

                if (parts.size == 3) {

                    val h = parts[0].toDouble()
                    val m = parts[1].toDouble()
                    val s = parts[2].toDouble()

                    mediaDuration = h * 3600 + m * 60 + s
                }
            }

            if ("silence_start:" in line) {

                val value = line.substringAfter("silence_start:")
                    .trim()
                    .toDoubleOrNull()

                if (value != null)
                    silenceStarts += value
            }

            if ("silence_end:" in line) {

                val value = line.substringAfter("silence_end:")
                    .substringBefore("|")
                    .trim()
                    .toDoubleOrNull()

                if (value != null)
                    silenceEnds += value
            }
        }

        process.waitFor()

        println("Media duration = $mediaDuration")
        println("Silence starts = $silenceStarts")
        println("Silence ends = $silenceEnds")

        if (silenceStarts.isNotEmpty() &&
            silenceStarts.first() < 0.05 &&
            silenceEnds.isNotEmpty()
        ) {

            intro = (silenceEnds.first() * 1000).toLong()
        }

        if (
            silenceStarts.isNotEmpty() &&
            silenceEnds.isNotEmpty()
        ) {

            val lastStart = silenceStarts.last()
            val lastEnd = silenceEnds.last()

            if (lastEnd >= mediaDuration - 0.2) {

                outro =
                    ((lastEnd - lastStart) * 1000).toLong()
            }
        }

        val recommendation = buildString {

            if (intro > 1000)
                append("Trim intro ${intro / 1000.0}s. ")

            if (outro > 1000)
                append("Trim outro ${outro / 1000.0}s.")
        }.ifBlank {
            "No recommendation"
        }

        return AudioAnalysis(
            introSilenceMs = intro,
            outroSilenceMs = outro,
            hasIntroSilence = intro > 0,
            hasOutroSilence = outro > 0,
            recommendation = recommendation
        )
    }
}