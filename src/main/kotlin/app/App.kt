package com.michel.djprepstudio.app

import javax.swing.SwingUtilities

class App {

    fun run() {

        SwingUtilities.invokeLater {

            AppController().start()

        }

    }

}