package com.michel.djlibrary.app

import com.michel.djlibrary.scanner.DirectoryScanner
import javax.swing.JFileChooser

class App {

    fun run() {

        val musicFolder = chooseFolder() ?: return

        println("------------------------------------")
        println("DJ Library Manager V0.1")
        println("------------------------------------")
        println("Analyse de : $musicFolder")
        println()

        val scanner = DirectoryScanner()
        val files = scanner.scan(musicFolder)

        println("${files.size} fichier(s) MP3 trouvé(s)")
        println()

        files.forEach {
            println(it)
        }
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