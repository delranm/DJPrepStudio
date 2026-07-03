package com.michel.djprepstudio.ui.model

import com.michel.djprepstudio.model.Track
import javax.swing.table.AbstractTableModel

/**
 * Table model for Track objects.
 */
class TrackTableModel : AbstractTableModel() {

    private val columns = arrayOf(
        "Status",
        "Filename",
        "Artist",
        "Title",
        "Genre",
        "Length",
        "Bitrate"
    )

    private val tracks = mutableListOf<Track>()

    override fun getRowCount(): Int = tracks.size

    override fun getColumnCount(): Int = columns.size

    override fun getColumnName(column: Int): String =
        columns[column]

    override fun getValueAt(row: Int, column: Int): Any {

        val track = tracks[row]

        return when (column) {

            0 -> ""

            1 -> track.file.fileName.toString()

            2 -> track.artist

            3 -> track.title

            4 -> track.genre

            5 -> formatDuration(track.duration)

            6 -> "${track.bitRate} kb/s"

            else -> ""

        }

    }

    fun setTracks(newTracks: List<Track>) {

        tracks.clear()

        tracks.addAll(newTracks)

        fireTableDataChanged()

    }

    fun clear() {

        tracks.clear()

        fireTableDataChanged()

    }

    fun getTrack(row: Int): Track =
        tracks[row]

    private fun formatDuration(seconds: Long): String {

        val minutes = seconds / 60

        val remaining = seconds % 60

        return "%d:%02d".format(minutes, remaining)

    }

    fun isEmpty(): Boolean = tracks.isEmpty()


}