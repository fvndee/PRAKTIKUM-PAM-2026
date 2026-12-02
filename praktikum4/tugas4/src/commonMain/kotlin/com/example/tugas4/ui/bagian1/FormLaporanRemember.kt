package com.example.tugas4.ui.bagian1

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Q2: perbaikan dari [FormLaporanVariabelBiasa] dengan `remember` + `mutableStateOf`.
 *
 * - `mutableStateOf` membuat nilai yang diawasi Compose: menulis `judul = ...` memicu recomposition.
 * - `remember` menyimpan objek state itu di slot composable, jadi isinya tidak dibuat ulang
 *   setiap kali composable dipanggil ulang.
 *
 * Saat [pakaiRemember] = false kita sengaja menghapus `remember`. State tetap memicu
 * recomposition, tetapi objek state-nya dibuat baru pada setiap pemanggilan, jadi nilainya
 * selalu kembali ke "" (state terlihat "hilang" setiap ketikan).
 */
@Composable
fun FormLaporanRemember(pakaiRemember: Boolean = true, onHapusRemember: () -> Unit = {}) {
    if (pakaiRemember) {
        var judul by remember { mutableStateOf("") }

        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it.take(40) },
            label = { Text("Judul (dengan remember)") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        )
        Text("${judul.length} dari 40 karakter")
    } else {
        val judul = mutableStateOf("")

        OutlinedTextField(
            value = judul.value,
            onValueChange = { judul.value = it.take(40) },
            label = { Text("Judul (tanpa remember)") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        )
        Text("${judul.value.length} dari 40 karakter - ketikan hilang tiap recomposition")
    }

    androidx.compose.material3.TextButton(onClick = onHapusRemember) {
        Text(if (pakaiRemember) "Hapus remember" else "Pasang remember lagi")
    }
}
