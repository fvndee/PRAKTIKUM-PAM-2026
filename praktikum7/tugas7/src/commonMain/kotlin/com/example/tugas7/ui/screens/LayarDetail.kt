package com.example.tugas7.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas7.viewmodel.DetailUiState

/**
 * Layar detail hanya menggambar keadaan yang diberikan.
 * Tidak ada pencarian data di sini; semua pengambilan ada di DetailViewModel.
 */
@Composable
fun LayarDetail(
    uiState: DetailUiState,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxWidth().padding(16.dp)) {
        Text("Detail laporan", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))

        when (uiState) {
            DetailUiState.Memuat -> Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(modifier = Modifier.width(24.dp))
                Spacer(Modifier.width(12.dp))
                Text("Memuat laporan...", style = MaterialTheme.typography.bodyMedium)
            }

            DetailUiState.TidakDitemukan -> Text("Laporan tidak ditemukan.")

            is DetailUiState.Ada -> {
                val laporan = uiState.laporan
                Text("#${laporan.id} ${laporan.judul}", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                Text("Lokasi: ${laporan.lokasi}", style = MaterialTheme.typography.bodyMedium)
                Text("Status: ${laporan.status}", style = MaterialTheme.typography.bodyMedium)
                Text("Deskripsi: ${laporan.deskripsi}", style = MaterialTheme.typography.bodyMedium)
            }
        }

        Spacer(Modifier.height(24.dp))
        OutlinedButton(onClick = onKembali) { Text("Kembali ke Beranda") }
    }
}


