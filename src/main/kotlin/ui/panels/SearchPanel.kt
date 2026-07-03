package com.michel.djprepstudio.ui.panels

import com.michel.djprepstudio.util.Messages
import com.michel.djprepstudio.util.UIFactory
import java.awt.FlowLayout
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.event.DocumentListener

class SearchPanel : JPanel(FlowLayout(FlowLayout.LEFT, 8, 5)) {

    private val searchField =
        UIFactory.createTextField(30)

    private val showingLabel =
        JLabel("Showing: 0")

    init {

        add(UIFactory.createLabel("${Messages.SEARCH}:"))

        add(searchField)

        add(showingLabel)
    }

    fun updateShowing(count: Int) {
        showingLabel.text = "Showing: $count"
    }

    fun getSearchText() = searchField.text

    fun addSearchListener(listener: DocumentListener) {
        searchField.document.addDocumentListener(listener)
    }
}