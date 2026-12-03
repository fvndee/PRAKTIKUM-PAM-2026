package com.example.tugas5.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Asisten punya state sendiri (penghitung). State ini yang dipakai untuk menguji
 * `saveState`/`restoreState` pada menu bawah di Bagian 2.
 */
@Composable
fun LayarAsisten(onKembali: () -> Unit, modifier: Modifier = Modifier) {
    var hitungan by rememberSaveable { mutableStateOf(0) }

    Column(modifier.fillMaxWidth().padding(16.dp)) {
        Text("Asisten", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))
        Text("Penghitung: $hitungan", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { hitungan++ }) { Text("Tambah") }
            OutlinedButton(onClick = { hitungan = 0 }) { Text("Reset") }
        }
        Spacer(Modifier.height(24.dp))
        OutlinedButton(onClick = onKembali) { Text("Kembali ke Beranda") }
    }
}
