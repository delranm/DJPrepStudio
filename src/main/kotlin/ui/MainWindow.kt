package com.michel.djprepstudio.ui

import com.michel.djprepstudio.app.AppController
import com.michel.djprepstudio.ui.model.TrackTableModel
import com.michel.djprepstudio.ui.panels.FolderPanel
import com.michel.djprepstudio.ui.panels.SearchPanel
import com.michel.djprepstudio.util.Constants
import java.awt.BorderLayout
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

        add(northPanel, BorderLayout.NORTH)

        add(JScrollPane(table), BorderLayout.CENTER)

        table.autoCreateRowSorter = true

        table.fillsViewportHeight = true

        table.setAutoCreateColumnsFromModel(true)

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION)

        table.rowSorter = sorter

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

    }


}