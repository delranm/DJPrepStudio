package com.michel.djlibrary.app

import com.michel.djlibrary.scanner.DirectoryScanner
import javax.swing.JFileChooser
import kotlin.system.measureTimeMillis
import java.util.logging.Level
import java.util.logging.Logger
import com.michel.djlibrary.library.LibraryManager
import com.michel.djlibrary.model.Track

class App {

    fun run() {

        Logger.getLogger("org.jaudiotagger").level = Level.SEVERE

        val musicFolder = chooseFolder() ?: return

        println("------------------------------------")
        println("DJ Library Manager V0.1")
        println("------------------------------------")
        println("Analyse de : $musicFolder")
        println()

        val manager = LibraryManager()

        lateinit var tracks: List<Track>

        val elapsed = measureTimeMillis {
            tracks = manager.scan(musicFolder)
        }


        tracks.take(10).forEach { track ->

            println("-----------------------------------")
            println(track.artist)
            println(track.title)
            println(track.genre)
            println("${track.duration} sec")
            println("${track.bitRate} kb/s")
        }


        println("${tracks.size} fichier(s) MP3 trouvé(s)")
        println("Temps d'analyse : ${elapsed} ms")
        println()

    }

    /**
     * Demande à l'utilisateur de choisir un dossier.
     * Retourne null si l'utilisateur annule.
     */
    private fun chooseFolder() = JFileChooser().run {

        dialogTitle = "Choisissez le dossier contenant les MP3"
        fileSelectionMode = JFileChooser.DIRECTORIES_ONLY

        if (showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
            selectedFile.toPath()
        else
            null
    }
}