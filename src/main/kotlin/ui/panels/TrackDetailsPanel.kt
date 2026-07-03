package com.michel.djprepstudio.ui.panels

import com.michel.djprepstudio.audio.AudioAnalysis
import com.michel.djprepstudio.model.Track
import java.awt.GridBagConstraints
import java.awt.GridBagLayout
import java.awt.Insets
import javax.swing.BorderFactory
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.SwingConstants

class TrackDetailsPanel : JPanel(GridBagLayout()) {

    private val filenameValue = JLabel("-")
    private val artistValue = JLabel("-")
    private val titleValue = JLabel("-")
    private val albumValue = JLabel("-")
    private val genreValue = JLabel("-")
    private val yearValue = JLabel("-")
    private val durationValue = JLabel("-")
    private val bitrateValue = JLabel("-")
    private val sampleRateValue = JLabel("-")
    private val introValue = JLabel("-")
    private val outroValue = JLabel("-")
    private val recommendationValue = JLabel("-")

    init {

        border = BorderFactory.createTitledBorder("Track Details")

        var row = 0

        addRow("Filename", filenameValue, row++)
        addRow("Artist", artistValue, row++)
        addRow("Title", titleValue, row++)
        addRow("Album", albumValue, row++)
        addRow("Genre", genreValue, row++)
        addRow("Year", yearValue, row++)
        addRow("Duration", durationValue, row++)
        addRow("Bitrate", bitrateValue, row++)
        addRow("Sample Rate", sampleRateValue, row++)

        addRow("Intro", introValue, row++)
        addRow("Outro", outroValue, row++)
        addRow("Recommendation", recommendationValue, row++)

    }

    private fun addRow(name: String, value: JLabel, row: Int) {

        val gbc = GridBagConstraints().apply {
            gridx = 0
            gridy = row
            anchor = GridBagConstraints.NORTHWEST
            insets = Insets(3, 6, 3, 6)
        }

        add(JLabel("$name:", SwingConstants.RIGHT), gbc)

        gbc.gridx = 1
        gbc.weightx = 1.0
        gbc.fill = GridBagConstraints.HORIZONTAL

        add(value, gbc)
    }

    fun display(track: Track?) {

        if (track == null) {

            filenameValue.text = "-"
            artistValue.text = "-"
            titleValue.text = "-"
            albumValue.text = "-"
            genreValue.text = "-"
            yearValue.text = "-"
            durationValue.text = "-"
            bitrateValue.text = "-"
            sampleRateValue.text = "-"

            return
        }

        filenameValue.text = track.file.fileName.toString()
        artistValue.text = track.artist
        titleValue.text = track.title
        albumValue.text = track.album
        genreValue.text = track.genre
        yearValue.text = track.year

        durationValue.text = formatDuration(track.duration)

        bitrateValue.text =
            if (track.bitRate > 0)
                "${track.bitRate} kb/s"
            else
                "-"

        sampleRateValue.text =
            if (track.sampleRate > 0)
                "${track.sampleRate} Hz"
            else
                "-"
    }

    private fun formatDuration(milliseconds: Long): String {

        if (milliseconds <= 0)
            return "-"

        val seconds = milliseconds / 1000
        val minutes = seconds / 60
        val remaining = seconds % 60

        return "%d:%02d".format(minutes, remaining)
    }

    fun displayAnalysis(analysis: AudioAnalysis?) {

        if (analysis == null) {

            introValue.text = "-"

            outroValue.text = "-"

            recommendationValue.text = "-"

            return
        }

        introValue.text =
            "%.2f s".format(analysis.introSilenceMs / 1000.0)

        outroValue.text =
            "%.2f s".format(analysis.outroSilenceMs / 1000.0)

        recommendationValue.text =
            analysis.recommendation
    }

}