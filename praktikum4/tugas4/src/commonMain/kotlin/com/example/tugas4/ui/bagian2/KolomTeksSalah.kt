package com.example.tugas4.ui.bagian2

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
 * KESALAHAN YANG DISENGAJA (stateful).
 * Komponen ini menyimpan isinya sendiri dengan `remember`. Parent tidak bisa
 * membaca, mengisi, atau mengosongkannya. Kalau dipakai dua kali, isi tiap instance
 * terpisah dan parent buta terhadap keduanya.
 */
@Composable
fun KolomTeksSalah(label: String) {
    var teks by remember { mutableStateOf("") }

    OutlinedTextField(
        value = teks,
        onValueChange = { teks = it },
        label = { Text(label) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
    )
}
