package com.example.tugas6.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugas6.data.PenyimpananLaporan
import com.example.tugas6.model.Laporan
import com.example.tugas6.ui.components.KolomTeks
import com.example.tugas6.viewmodel.FormLaporanViewModel

/**
 * View hanya menampilkan: membaca `uiState` dan meneruskan aksi pengguna.
 * Tidak ada aturan bisnis di sini (validasi dan penyimpanan ada di ViewModel).
 */
@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() },
    modifier: Modifier = Modifier,
) {
    val state by vm.uiState.collectAsState()

    Column(modifier = modifier.fillMaxWidth().padding(16.dp)) {
        Text("Laporan baru", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))

        KolomTeks("Judul", state.judul, onValueChange = vm::ubahJudul)
        state.galatJudul?.let {
            Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(start = 16.dp))
        }
        KolomTeks("Lokasi", state.lokasi, onValueChange = vm::ubahLokasi)
        KolomTeks("Deskripsi", state.deskripsi, onValueChange = vm::ubahDeskripsi)

        state.pesan?.let {
            Text(it, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(8.dp))
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedButton(onClick = vm::kosongkan, modifier = Modifier.weight(1f)) {
                Text("Kosongkan")
            }
            Button(
                onClick = vm::kirim,
                enabled = state.bisaKirim,
                modifier = Modifier.weight(1f),
            ) {
                Text("Kirim")
            }
        }
    }
}

/** Layar daftar; nanti membaca sumber yang sama dengan ViewModel. */
@Composable
fun DaftarLaporan(daftar: List<Laporan>, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth().padding(16.dp)) {
        Text("Daftar laporan (${daftar.size})", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))
        if (daftar.isEmpty()) {
            Text("Belum ada laporan. Kirim dari layar form.")
            return@Column
        }
        daftar.forEach { l ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            ) {
                Column(Modifier.padding(12.dp)) {
                    Text("#${l.id} ${l.judul}", style = MaterialTheme.typography.titleSmall)
                    Text("${l.lokasi} - ${l.deskripsi}", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun LaporKampusApp() {
    val vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() }
    val daftar by PenyimpananLaporan.laporan.collectAsState()

    FormLaporanScreen(vm)
    Spacer(Modifier.height(16.dp))
    DaftarLaporan(daftar)
}

