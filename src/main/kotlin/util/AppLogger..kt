package com.michel.djprepstudio.util

/**
 * Application logger.
 */
object AppLogger {

    fun info(message: String) {
        println(message)
    }

    fun warn(message: String) {
        println("WARNING: $message")
    }

    fun error(message: String) {
        println("ERROR: $message")
    }

}