package com.example.tugas4.ui.bagian1

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Q3: `remember` vs `rememberSaveable` saat layar diputar.
 *
 * Saat rotasi, Android membuang Activity lama dan membuat yang baru. `remember` hanya
 * hidup selama komposisi berjalan, jadi ikut hilang. `rememberSaveable` menitipkan nilai
 * ke Bundle Activity, jadi dipulihkan setelah Activity baru berdiri.
 */
@Composable
fun FormPutarLayar() {
    var denganRemember by remember { mutableStateOf("") }
    var denganSaveable by rememberSaveable { mutableStateOf("") }

    OutlinedTextField(
        value = denganRemember,
        onValueChange = { denganRemember = it },
        label = { Text("remember") },
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
    )
    OutlinedTextField(
        value = denganSaveable,
        onValueChange = { denganSaveable = it },
        label = { Text("rememberSaveable") },
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
    )
    Text("Putar emulator: kolom remember kosong lagi, rememberSaveable tetap.")
}
