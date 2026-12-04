package com.example.tugas8

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas8.domain.Koordinat
import com.example.tugas8.domain.gedungTerdekat
import com.example.tugas8.platform.Pemberitahu
import com.example.tugas8.platform.TombolFoto
import com.example.tugas8.platform.getar

/**
 * Satu pemanggilan di commonMain; implementasinya datang dari titik masuk
 * tiap platform (MainActivity / main desktop).
 */
@Composable
fun Tugas8App(pemberitahu: Pemberitahu) {
    var status by remember { mutableStateOf("Belum ada aksi") }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.Top,
            ) {
                Text("Fitur Khusus Platform", style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(8.dp))
                Text("Pertemuan 8 - expect/actual, izin, dan fitur per platform")
                Spacer(Modifier.height(16.dp))

                Button(onClick = { getar(); status = "getar() dipanggil" }) {
                    Text("Getar")
                }
                Spacer(Modifier.height(8.dp))
                Button(onClick = {
                    val posisi = Koordinat(-6.9705, 107.6305)
                    status = "Gedung terdekat: ${gedungTerdekat(posisi)}"
                }) {
                    Text("Gedung terdekat")
                }
                Spacer(Modifier.height(8.dp))
                Button(onClick = {
                    pemberitahu.tampilkan("Laporan #7", "Diproses")
                    status = "Kabar status dikirim"
                }) {
                    Text("Kabar status")
                }
                Spacer(Modifier.height(8.dp))
                TombolFoto { foto ->
                    status = if (foto == null) {
                        "Tanpa foto, laporan tetap terkirim"
                    } else {
                        "Foto terambil: ${foto.size} byte"
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text("Status: $status")
            }
        }
    }
}

