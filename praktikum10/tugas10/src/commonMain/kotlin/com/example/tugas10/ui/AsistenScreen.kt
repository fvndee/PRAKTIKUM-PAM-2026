package com.example.tugas10.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas10.viewmodel.AsistenUiState
import com.example.tugas10.viewmodel.AsistenViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AsistenScreen(
    vm: AsistenViewModel = koinViewModel(),
    modifier: Modifier = Modifier,
) {
    val state by vm.ui.collectAsState()

    Column(modifier.padding(16.dp)) {
        Text("Asisten", style = MaterialTheme.typography.titleLarge)
        Button(onClick = { vm.minta("AC di GKU 1 R201 netes ke meja") }) {
            Text("Minta saran")
        }
        when (val s = state) {
            AsistenUiState.Kosong -> Text("Belum ada saran")
            is AsistenUiState.Saran -> Text("Saran: ${s.saran.kategori} - ${s.saran.judul}")
            is AsistenUiState.Gagal -> Text("Gagal: ${s.pesan}")
        }
    }
}
