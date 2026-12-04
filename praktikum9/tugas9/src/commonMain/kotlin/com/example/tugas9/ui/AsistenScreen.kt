package com.example.tugas9.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas9.ai.AsistenPalsu
import com.example.tugas9.ai.SaranLaporan
import com.example.tugas9.ui.AsistenUiState

@Composable
fun AsistenScreen(
    ui: AsistenUiState,
    onMinta: (String) -> Unit,
    onKosongkan: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var deskripsi by remember { mutableStateOf("") }
    var diterapkan by remember { mutableStateOf<String?>(null) }

    Column(modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Asisten laporan", style = MaterialTheme.typography.headlineSmall)
        Text("AI hanya menyarankan; kamu yang memutuskan.", style = MaterialTheme.typography.bodySmall)

        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi kerusakan") },
            modifier = Modifier.fillMaxWidth(),
            enabled = ui !is AsistenUiState.Memuat,
        )

        Button(
            onClick = { onMinta(deskripsi) },
            enabled = ui !is AsistenUiState.Memuat,
        ) { Text("Minta saran") }

        when (ui) {
            AsistenUiState.Kosong -> Text("Saran belum diminta.")
            AsistenUiState.Memuat -> Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                CircularProgressIndicator(modifier = Modifier.height(24.dp))
                Spacer(Modifier.height(8.dp))
                Text("  Meminta saran...")
            }
            is AsistenUiState.Gagal -> {
                Text(ui.pesan, color = MaterialTheme.colorScheme.error)
                Button(onClick = { onMinta(deskripsi) }) { Text("Coba lagi") }
            }
            is AsistenUiState.Saran -> KartuSaran(
                awal = ui.isi,
                onPakai = { diterapkan = "Diterapkan ke form: ${it.kategori} / ${it.gedung} / ${it.urgensi}" },
                onAbaikan = { onKosongkan() },
            )
        }

        diterapkan?.let { Text(it, color = MaterialTheme.colorScheme.primary) }
    }
}

@Composable
private fun KartuSaran(
    awal: SaranLaporan,
    onPakai: (SaranLaporan) -> Unit,
    onAbaikan: () -> Unit,
) {
    // Setiap kolom bisa dikoreksi sebelum dipakai.
    var kategori by remember(awal) { mutableStateOf(awal.kategori) }
    var gedung by remember(awal) { mutableStateOf(awal.gedung) }
    var urgensi by remember(awal) { mutableStateOf(awal.urgensi) }

    Text("Saran AI", style = MaterialTheme.typography.titleMedium)
    OutlinedTextField(kategori, { kategori = it }, label = { Text("Kategori") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(gedung, { gedung = it }, label = { Text("Gedung") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(urgensi, { urgensi = it }, label = { Text("Urgensi") }, modifier = Modifier.fillMaxWidth())
    if (awal.alasan.isNotBlank()) {
        Text("Alasan: ${awal.alasan}", style = MaterialTheme.typography.bodySmall)
    }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = {
            onPakai(awal.copy(kategori = kategori, gedung = gedung, urgensi = urgensi))
        }) { Text("Pakai") }
        Button(onClick = onAbaikan) { Text("Abaikan") }
    }
}

