package com.michel.djprepstudio.app

import com.michel.djprepstudio.ui.MainWindow

/**
 * Coordinates the application.
 */
class AppController {

    private val mainWindow = MainWindow()

    fun start() {
        mainWindow.isVisible = true
    }
}