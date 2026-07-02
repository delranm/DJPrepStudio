package com.michel.djprepstudio.app

import com.michel.djprepstudio.ui.MainWindow
import javax.swing.SwingUtilities

class App {

    fun run() {

        SwingUtilities.invokeLater {

            MainWindow().isVisible = true

        }

    }

}