package com.example.tugas3

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main(args: Array<String>) {
    val bagian = args.firstOrNull { it.startsWith("--bagian=") }
        ?.substringAfter("--bagian=")?.toIntOrNull() ?: 0

    args.firstOrNull { it.startsWith("--render=") }?.let {
        renderKePng(it.substringAfter("--render="))
        return
    }

    if (args.contains("--cek")) {
        cekUlangi()
        return
    }

    if (args.contains("--ukur")) {
        ukurDaftar()
        return
    }

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = if (bagian > 0) "LaporKampus - Bagian $bagian" else "LaporKampus",
            state = rememberWindowState(width = 420.dp, height = 860.dp),
        ) {
            if (bagian > 0) HalamanLatihan(bagian) else LaporKampusApp()
        }
    }
}
