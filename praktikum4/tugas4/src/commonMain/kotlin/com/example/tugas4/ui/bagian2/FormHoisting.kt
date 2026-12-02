package com.example.tugas4.ui.bagian2

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.tugas4.ui.components.KolomTeks

/**
 * Q1: satu komponen `KolomTeks` dipakai ulang untuk judul, lokasi, dan deskripsi.
 * FormLaporan satu-satunya pemilik state, jadi pratinjau bisa membaca ketiganya.
 */
@Composable
fun FormHoisting() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    KolomTeks("Judul", judul) { judul = it }
    KolomTeks("Lokasi", lokasi) { lokasi = it }
    KolomTeks("Deskripsi", deskripsi) { deskripsi = it }
    Text("Pratinjau: $judul di $lokasi - $deskripsi")
}
