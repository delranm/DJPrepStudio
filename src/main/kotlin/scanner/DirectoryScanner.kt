package com.michel.djprepstudio.scanner

import java.nio.file.Files
import java.nio.file.Path
import java.util.stream.Collectors

class DirectoryScanner {

    fun scan(folder: Path): List<Path> {

        Files.walk(folder).use { stream ->

            return stream
                .filter { Files.isRegularFile(it) }
                .filter { it.fileName.toString().lowercase().endsWith(".mp3") }
                .sorted()
                .collect(Collectors.toList())
        }
    }
}