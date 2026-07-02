package com.michel.djprepstudio.app

import com.michel.djprepstudio.library.LibraryManager
import com.michel.djprepstudio.model.Track
import java.nio.file.Path

private val libraryManager = LibraryManager()

/**
 * Coordinates interactions between the UI and the application logic.
 */
class AppController {

    private val libraryManager = LibraryManager()

    private var selectedFolder: Path? = null

    fun setSelectedFolder(folder: Path) {
        selectedFolder = folder
    }

    fun getSelectedFolder(): Path? = selectedFolder

    fun scanCurrentFolder(): List<Track> {

        val folder = selectedFolder ?: return emptyList()

        return libraryManager.scan(folder)

    }
}