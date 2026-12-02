package com.example.tugas3

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() {
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "LaporKampus",
            state = rememberWindowState(width = 420.dp, height = 860.dp),
        ) {
            LaporKampusApp()
        }
    }
}
