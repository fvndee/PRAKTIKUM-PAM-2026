package com.example.tugas8

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.example.tugas8.platform.PemberitahuDesktop

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas 8 - Fitur Khusus Platform",
        state = rememberWindowState(width = 420.dp, height = 780.dp),
    ) {
        Tugas8App(PemberitahuDesktop())
    }
}




