package com.example.tugas6

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas 6 - Networking REST API dengan Ktor",
        state = rememberWindowState(width = 420.dp, height = 860.dp),
    ) {
        Tugas6App()
    }
}


