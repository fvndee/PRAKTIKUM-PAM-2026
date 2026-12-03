package com.example.tugas4.ui.bagian2

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import com.example.tugas4.ui.components.KolomTeks

/**
 * Q3: ulangi kesalahan umum, tangkap layar hasilnya, lalu perbaiki.
 *
 * Kesalahan: tiap kolom memakai [KolomTeksSalah] yang menyimpan state sendiri
 * (`remember` di dalam komponen). Parent tidak bisa membaca, mengisi, atau
 * mengosongkan kolom itu, jadi pratinjau selalu kosong walau kolom sudah diketik.
 *
 * Perbaikan: state ditarik ke atas (hoisting) lalu kolom memakai [KolomTeks]
 * stateless lagi. Versi salah disembunyikan supaya pratinjau hasil perbaikan
 * tidak tertutup keyboard di tangkapan layar.
 */
@Composable
fun DuaKolomSalah() {
    var diperbaiki by remember { mutableStateOf(false) }

    if (diperbaiki) {
        Text("Sesudah diperbaiki: state di-hoist ke FormLaporan",
            color = MaterialTheme.colorScheme.primary)
        var judul by remember { mutableStateOf("") }
        var lokasi by remember { mutableStateOf("") }
        Text("Pratinjau: $judul / $lokasi")
        KolomTeks("Judul", judul) { judul = it }
        KolomTeks("Lokasi", lokasi) { lokasi = it }
    }

    // Pratinjau di atas kolom yang salah juga, supaya tidak tertutup keyboard.
    Text("Sebelum diperbaiki: tiap kolom menyimpan state sendiri")
    Text(
        "Pratinjau: (parent tidak bisa membaca isi kolom di bawah)",
        color = Color(0xFFB3261E),
    )

    AnimatedVisibility(visible = !diperbaiki) {
        Column {
            KolomTeksSalah("Judul")
            KolomTeksSalah("Lokasi")
        }
    }

    TextButton(onClick = { diperbaiki = !diperbaiki }) {
        Text(if (diperbaiki) "Kembali ke versi salah" else "Perbaiki: tarik state ke form")
    }
}
