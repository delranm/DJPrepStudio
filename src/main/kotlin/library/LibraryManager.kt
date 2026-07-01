package com.michel.djprepstudio.library

import com.michel.djprepstudio.audio.MetadataReader
import com.michel.djprepstudio.model.Track
import com.michel.djprepstudio.scanner.DirectoryScanner
import java.nio.file.Path

class LibraryManager {

    private val scanner = DirectoryScanner()
    private val reader = MetadataReader()

    fun scan(folder: Path): List<Track> {

        val files = scanner.scan(folder)

        return files.map { reader.read(it) }
    }
}