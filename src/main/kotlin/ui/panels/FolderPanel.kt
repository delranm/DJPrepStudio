package com.michel.djprepstudio.ui.panels

import com.michel.djprepstudio.util.Messages
import com.michel.djprepstudio.util.UIFactory
import java.awt.FlowLayout
import javax.swing.JButton
import javax.swing.JPanel
import javax.swing.JTextField

/**
 * Folder selection panel.
 */
class FolderPanel : JPanel(FlowLayout(FlowLayout.LEFT)) {

    val folderField: JTextField =
        UIFactory.createTextField(45)

    val browseButton: JButton =
        UIFactory.createButton(Messages.BROWSE)

    val scanButton: JButton =
        UIFactory.createButton(Messages.SCAN)

    init {

        add(UIFactory.createLabel("${Messages.MUSIC_FOLDER}:"))

        add(folderField)

        add(browseButton)

        add(scanButton)

        scanButton.isEnabled = false

    }

    fun getFolder(): String =
        folderField.text

    fun setFolder(path: String) {
        folderField.text = path
    }

    fun setScanEnabled(enabled: Boolean) {
        scanButton.isEnabled = enabled
    }

}