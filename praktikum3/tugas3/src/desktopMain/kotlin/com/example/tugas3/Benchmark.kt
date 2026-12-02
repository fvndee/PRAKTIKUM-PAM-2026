package com.example.tugas3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.use
import com.example.tugas3.data.contohLaporan
import com.example.tugas3.ui.components.KartuLaporan
import kotlin.system.measureTimeMillis

/**
 * 200 laporan. Column + forEach menyusun semua anak; LazyColumn hanya yang terlihat.
 * Jalankan: ./gradlew :run --args="--ukur"
 */
fun ukurDaftar() {
    val semua = contohLaporan

    var disusunColumn = 0
    val column: @Composable () -> Unit = {
        Column(Modifier.fillMaxSize()) {
            semua.forEach {
                disusunColumn++
                KartuLaporan(it)
            }
        }
    }

    var disusunLazy = 0
    val lazy: @Composable () -> Unit = {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(semua, key = { it.id }) {
                disusunLazy++
                KartuLaporan(it)
            }
        }
    }

    val msColumn = ukur(column)
    val msLazy = ukur(lazy)
    println("Column + forEach: $msColumn ms, $disusunColumn kartu disusun")
    println("LazyColumn     : $msLazy ms, $disusunLazy kartu disusun (sisanya menunggu digulir)")
}

private fun ukur(isi: @Composable () -> Unit): Long {
    val scene = ImageComposeScene(width = 822, height = 1782, density = Density(2.0f), content = isi)
    var ms = 0L
    scene.use { s ->
        ms = measureTimeMillis { s.render() }
    }
    return ms
}
