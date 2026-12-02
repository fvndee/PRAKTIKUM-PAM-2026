package com.example.tugas3

import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.unit.Density
import androidx.compose.ui.use
import org.jetbrains.skia.Image
import java.io.File

/**
 * Bukti desktop tanpa membuka jendela: render Compose ke PNG ukuran layar ponsel.
 * Jalankan: ./gradlew :run --args="--render=<folder>"
 */
fun renderKePng(folder: String) {
    val target = File(folder).apply { mkdirs() }
    render("android-daftar.png", target) { LaporKampusApp() }
    render("android-bagian1.png", target) { HalamanLatihan(1) }
    render("android-bagian2.png", target) { HalamanLatihan(2) }
    render("android-bagian3.png", target) { HalamanLatihan(3) }
    render("android-alignment.png", target) { HalamanAlignment() }
    println("render OK -> ${target.absolutePath}")
}

private fun render(
    nama: String,
    folder: File,
    isi: @androidx.compose.runtime.Composable () -> Unit,
) {
    val scene = ImageComposeScene(width = 822, height = 1782, density = Density(2.0f), content = isi)
    scene.use { s ->
        val image: Image = s.render()
        File(folder, nama).writeBytes(image.encodeToData()!!.bytes)
    }
}
