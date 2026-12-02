package com.example.tugas4

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas 4 - State & MVVM",
        state = rememberWindowState(width = 420.dp, height = 860.dp),
    ) {
        Tugas4App()
    }
}
