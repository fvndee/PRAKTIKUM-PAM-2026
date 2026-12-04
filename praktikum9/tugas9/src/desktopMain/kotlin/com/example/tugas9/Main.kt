package com.example.tugas9

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.example.tugas9.ai.AsistenGemini
import com.example.tugas9.ai.AsistenPalsu
import io.ktor.client.engine.cio.CIO

fun main() = application {
    val kunci = System.getenv("GEMINI_API_KEY").orEmpty()
    val asisten = if (kunci.isBlank()) AsistenPalsu() else AsistenGemini(kunci, CIO.create())

    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas 9 - Integrasi Gemini",
        state = rememberWindowState(width = 420.dp, height = 820.dp),
    ) {
        Tugas9App(asisten)
    }
}
