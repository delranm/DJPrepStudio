package com.michel.djprepstudio.ui

import com.michel.djprepstudio.util.Messages
import javax.swing.JMenu
import javax.swing.JMenuBar

/**
 * Main application menu.
 */
class AppMenuBar : JMenuBar() {

    init {

        add(JMenu(Messages.FILE))
        add(JMenu(Messages.ANALYSIS))
        add(JMenu(Messages.TOOLS))
        add(JMenu(Messages.HELP))

    }

}