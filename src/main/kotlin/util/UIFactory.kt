package com.michel.djprepstudio.util

import javax.swing.JButton
import javax.swing.JLabel
import javax.swing.JTextField

/**
 * Factory methods for Swing UI components.
 */
object UIFactory {

    fun createButton(text: String): JButton =
        JButton(text)

    fun createLabel(text: String): JLabel =
        JLabel(text)

    fun createTextField(columns: Int): JTextField =
        JTextField(columns)
}