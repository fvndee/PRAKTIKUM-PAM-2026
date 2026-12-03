package com.example.tugas5.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas5.data.PenyimpananLaporan

/**
 * Detail hanya menerima id. Datanya dicari sendiri dari sumber, bukan dikirim
 * sebagai objek, supaya layar tetap benar walau data berubah di tempat lain.
 */
@Composable
fun LayarDetail(id: Int, onKembali: () -> Unit, modifier: Modifier = Modifier) {
    val daftar by PenyimpananLaporan.laporan.collectAsState()
    val laporan = daftar.find { it.id == id }

    Column(modifier.fillMaxWidth().padding(16.dp)) {
        Text("Detail laporan", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))

        if (laporan == null) {
            Text("Laporan #$id tidak ditemukan.")
        } else {
            Text("#${laporan.id} ${laporan.judul}", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            Text("Lokasi: ${laporan.lokasi}", style = MaterialTheme.typography.bodyMedium)
            Text("Status: ${laporan.status}", style = MaterialTheme.typography.bodyMedium)
            Text("Deskripsi: ${laporan.deskripsi}", style = MaterialTheme.typography.bodyMedium)
        }

        Spacer(Modifier.height(24.dp))
        OutlinedButton(onClick = onKembali) { Text("Kembali ke Beranda") }
    }
}
