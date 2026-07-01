package com.michel.djlibrary.library

import com.michel.djlibrary.audio.MetadataReader
import com.michel.djlibrary.model.Track
import com.michel.djlibrary.scanner.DirectoryScanner
import java.nio.file.Path

class LibraryManager {

    private val scanner = DirectoryScanner()
    private val reader = MetadataReader()

    fun scan(folder: Path): List<Track> {

        val files = scanner.scan(folder)

        return files.map { reader.read(it) }
    }
}