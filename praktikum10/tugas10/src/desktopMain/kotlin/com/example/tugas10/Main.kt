package com.example.tugas10

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas 10 - Testing, DI, Debugging",
        state = rememberWindowState(width = 420.dp, height = 780.dp),
    ) {
        Tugas10App()
    }
}
