package com.example.tugas4.ui.bagian1

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas4.Catatan

/**
 * Q1: state disimpan di variabel biasa (`var judul = ""`).
 * Nilainya berubah di memori, tetapi tidak ada yang memberi tahu Compose,
 * jadi tidak pernah ada recomposition: teks penghitung tetap "0 dari 40 karakter"
 * dan kotak teks kembali kosong setiap kali Compose menggambar ulang.
 */
@Composable
fun FormLaporanVariabelBiasa() {
    var judul = ""

    OutlinedTextField(
        value = judul,
        onValueChange = { baru ->
            judul = baru
            Catatan.tulis("variabel biasa -> judul=\"$baru\", panjang=${baru.length}")
        },
        label = { Text("Judul") },
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
    )
    Text("${judul.length} dari 40 karakter (teks ini TIDAK ikut berubah)")
    Text("log di layar: ${Catatan.baris.size} baris")
}
