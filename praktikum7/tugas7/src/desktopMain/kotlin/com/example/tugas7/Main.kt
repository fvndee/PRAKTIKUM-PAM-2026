package com.example.tugas7

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.example.tugas7.data.DriverFactory

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas 5 - Navigasi Antar Layar",
        state = rememberWindowState(width = 420.dp, height = 860.dp),
    ) {
        Tugas7App(DriverFactory())
    }
}


