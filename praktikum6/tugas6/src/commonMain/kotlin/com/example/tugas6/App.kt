package com.example.tugas6

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugas6.viewmodel.DaftarUiState
import com.example.tugas6.viewmodel.LaporanViewModel

@Composable
fun Tugas6App() {
    val vm: LaporanViewModel = viewModel { LaporanViewModel() }
    val state by vm.uiState.collectAsState()
    MaterialTheme {
        Column(Modifier.fillMaxSize().padding(16.dp)) {
            Text("Laporan dari REST API", style = MaterialTheme.typography.headlineSmall)
            when (val current = state) {
                DaftarUiState.Memuat -> CircularProgressIndicator()
                is DaftarUiState.Gagal -> {
                    Text(current.pesan, color = MaterialTheme.colorScheme.error)
                    Button(onClick = vm::muat) { Text("Coba lagi") }
                }
                is DaftarUiState.Berhasil -> LazyColumn {
                    items(current.laporan, key = { it.id }) { laporan ->
                        Text("#${laporan.id} ${laporan.judul}", style = MaterialTheme.typography.titleMedium)
                        Text(laporan.deskripsi)
                    }
                }
            }
        }
    }
}
