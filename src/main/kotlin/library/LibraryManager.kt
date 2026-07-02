package com.michel.djprepstudio.library

import com.michel.djprepstudio.audio.MetadataReader
import com.michel.djprepstudio.model.Track
import com.michel.djprepstudio.scanner.DirectoryScanner
import java.nio.file.Path

class LibraryManager {

    private val scanner = DirectoryScanner()
    private val reader = MetadataReader()

    private val tracks = mutableListOf<Track>()

    fun scan(folder: Path): List<Track> {

        tracks.clear()

        tracks += scanner.scan(folder)
            .map { reader.read(it) }

        return tracks
    }

    fun getTracks(): List<Track> = tracks
}