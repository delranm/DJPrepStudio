package com.michel.djprepstudio.ui

import javax.swing.table.AbstractTableModel

/**
 * Table model for tracks.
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

    override fun getRowCount(): Int = 0

    override fun getColumnCount(): Int = columns.size

    override fun getColumnName(column: Int): String =
        columns[column]

    override fun getValueAt(
        rowIndex: Int,
        columnIndex: Int
    ): Any = ""
}
