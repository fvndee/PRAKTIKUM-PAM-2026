package org.example.praktikum1

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Praktikum 1 - ${platformName()}",
        state = rememberWindowState(width = 480.dp, height = 320.dp),
    ) {
        App()
    }
}
