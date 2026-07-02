package com.michel.djprepstudio.ui

import com.michel.djprepstudio.util.Constants
import java.awt.BorderLayout
import javax.swing.JFrame
import javax.swing.JScrollPane
import javax.swing.JTable

/**
 * Main application window.
 */
class MainWindow : JFrame(Constants.APP_NAME) {

    private val table = JTable(TrackTableModel())

    private val statusBar = StatusBar()

    init {

        defaultCloseOperation = EXIT_ON_CLOSE

        setSize(
            Constants.DEFAULT_WINDOW_WIDTH,
            Constants.DEFAULT_WINDOW_HEIGHT
        )

        setLocationRelativeTo(null)

        layout = BorderLayout()

        add(JScrollPane(table), BorderLayout.CENTER)

        add(statusBar, BorderLayout.SOUTH)

    }
}