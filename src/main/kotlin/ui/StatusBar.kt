package com.michel.djprepstudio.ui

import java.awt.BorderLayout
import javax.swing.JLabel
import javax.swing.JPanel

/**
 * Application status bar.
 */
class StatusBar : JPanel(BorderLayout()) {

    private val label = JLabel("Ready")

    init {
        add(label, BorderLayout.WEST)
    }

    fun setMessage(message: String) {
        label.text = message
    }
}