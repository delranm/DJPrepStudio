package com.michel.djprepstudio.ui.panels

import com.michel.djprepstudio.util.Messages
import com.michel.djprepstudio.util.UIFactory
import java.awt.BorderLayout
import javax.swing.JLabel
import javax.swing.JPanel

/**
 * Search panel.
 */
class SearchPanel : JPanel(BorderLayout()) {

    private val searchField =
        UIFactory.createTextField(25)

    private val trackCount =
        JLabel("Tracks: 0")

    init {

        add(
            UIFactory.createLabel("${Messages.SEARCH}: "),
            BorderLayout.WEST
        )

        add(searchField, BorderLayout.CENTER)

        add(trackCount, BorderLayout.EAST)

    }

    fun updateTrackCount(count: Int) {
        trackCount.text = "Tracks: $count"
    }

}