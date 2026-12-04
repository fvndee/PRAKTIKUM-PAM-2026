package com.example.tugas9

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas 9 - Integrasi Gemini",
        state = rememberWindowState(width = 420.dp, height = 820.dp),
    ) {
        Tugas9App(com.example.tugas9.ai.AsistenPalsu())
    }
}

