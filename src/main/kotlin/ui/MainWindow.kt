package com.michel.djprepstudio.ui

import com.michel.djprepstudio.app.AppController
import com.michel.djprepstudio.audio.AudioAnalyzer
import com.michel.djprepstudio.ui.model.TrackTableModel
import com.michel.djprepstudio.ui.panels.FolderPanel
import com.michel.djprepstudio.ui.panels.SearchPanel
import com.michel.djprepstudio.ui.panels.TrackDetailsPanel
import com.michel.djprepstudio.util.Constants
import java.awt.BorderLayout
import java.awt.event.MouseAdapter
import java.awt.event.MouseEvent
import java.util.regex.Pattern
import javax.swing.*
import javax.swing.event.DocumentEvent
import javax.swing.event.DocumentListener
import javax.swing.table.TableRowSorter

/**
 * Main application window.
 */
class MainWindow : JFrame(Constants.APP_NAME) {

    private val tableModel = TrackTableModel()

    private val table = JTable(tableModel)

    private val sorter = TableRowSorter(tableModel)

    private val folderPanel =
        FolderPanel()

    private val searchPanel =
        SearchPanel()

    private val statusBar =
        StatusBar()

    private val controller = AppController()

    private val trackDetailsPanel = TrackDetailsPanel()

    private val analyzeButton =
        JButton("Analyze")

    private val audioAnalyzer = AudioAnalyzer(
        "C:\\Users\\mdelr\\AppData\\Local\\Microsoft\\WinGet\\Packages\\Gyan.FFmpeg_Microsoft.Winget.Source_8wekyb3d8bbwe\\ffmpeg-8.1.1-full_build\\bin\\ffmpeg.exe"
    )

    init {

        defaultCloseOperation = EXIT_ON_CLOSE

        setSize(
            Constants.DEFAULT_WINDOW_WIDTH,
            Constants.DEFAULT_WINDOW_HEIGHT
        )

        setLocationRelativeTo(null)

        layout = BorderLayout()

        jMenuBar = AppMenuBar()

        val northPanel = JPanel()

        northPanel.layout = BoxLayout(
            northPanel,
            BoxLayout.Y_AXIS
        )

        northPanel.add(folderPanel)
        northPanel.add(searchPanel)

        val buttonPanel = JPanel(BorderLayout())

        buttonPanel.add(analyzeButton, BorderLayout.WEST)

        northPanel.add(buttonPanel)

        add(northPanel, BorderLayout.NORTH)

        val splitPane = JSplitPane(
            JSplitPane.HORIZONTAL_SPLIT,
            JScrollPane(table),
            trackDetailsPanel
        )

        splitPane.resizeWeight = 0.75
        splitPane.dividerLocation = 700

        add(splitPane, BorderLayout.CENTER)

        table.autoCreateRowSorter = true

        table.fillsViewportHeight = true

        table.setAutoCreateColumnsFromModel(true)

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION)

        table.rowSorter = sorter

        table.selectionModel.addListSelectionListener {

            if (it.valueIsAdjusting) return@addListSelectionListener

            val viewRow = table.selectedRow

            if (viewRow < 0) {
                trackDetailsPanel.display(null)
                return@addListSelectionListener
            }

            val modelRow = table.convertRowIndexToModel(viewRow)

            trackDetailsPanel.display(
                tableModel.getTrack(modelRow)
            )
        }

        add(statusBar, BorderLayout.SOUTH)

        folderPanel.browseButton.addActionListener {

            val chooser = JFileChooser()

            chooser.fileSelectionMode = JFileChooser.DIRECTORIES_ONLY

            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {

                val folder = chooser.selectedFile.toPath()

                controller.setSelectedFolder(folder)

                folderPanel.setFolder(folder.toString())

                folderPanel.setScanEnabled(true)

                statusBar.setMessage("Folder selected")

            }

        }

        folderPanel.scanButton.addActionListener {

            folderPanel.setScanEnabled(false)

            statusBar.setMessage("Scanning...")

            val tracks = controller.scanCurrentFolder()

            tableModel.setTracks(tracks)

            searchPanel.updateShowing(table.rowCount)

            statusBar.setMessage("${tracks.size} tracks loaded")

            folderPanel.setScanEnabled(true)
        }

        analyzeButton.addActionListener {

            val viewRow = table.selectedRow

            if (viewRow < 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please select a track."
                )
                return@addActionListener
            }

            val modelRow = table.convertRowIndexToModel(viewRow)

            val track = tableModel.getTrack(modelRow)

            if (track.analysis == null) {
                statusBar.setMessage("Analyzing...")

                if (!track.isAnalyzed) {
                    statusBar.setMessage("Analyzing ${track.title}...")
                    track.analysis = audioAnalyzer.analyze(track)
                }
            }

            trackDetailsPanel.display(track)
            trackDetailsPanel.displayAnalysis(track.analysis)

            statusBar.setMessage("Analysis completed")
        }


        searchPanel.addSearchListener(
            object : DocumentListener {

                override fun insertUpdate(e: DocumentEvent) = updateFilter()

                override fun removeUpdate(e: DocumentEvent) = updateFilter()

                override fun changedUpdate(e: DocumentEvent) = updateFilter()

                private fun updateFilter() {

                    val text = searchPanel.getSearchText()

                    if (text.isBlank()) {
                        sorter.rowFilter = null
                    } else {
                        sorter.rowFilter =
                            RowFilter.regexFilter("(?i)${Pattern.quote(text)}")
                    }

                    searchPanel.updateShowing(table.rowCount)
                }

            }
        )

        table.addMouseListener(object : MouseAdapter() {

            override fun mouseClicked(e: MouseEvent) {

                if (e.clickCount != 2)
                    return

                val row = table.selectedRow

                if (row < 0)
                    return

                val modelRow = table.convertRowIndexToModel(row)

                val track = tableModel.getTrack(modelRow)

                if (!track.isAnalyzed) {

                    statusBar.setMessage("Analyzing...")

                    track.analysis = audioAnalyzer.analyze(track)
                }

                trackDetailsPanel.display(track)
                trackDetailsPanel.displayAnalysis(track.analysis)

                statusBar.setMessage("Ready")
            }
        })

    }


}