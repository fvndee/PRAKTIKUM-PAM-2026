package com.example.tugas10.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.tugas10.viewmodel.FormLaporanViewModel
import org.koin.compose.viewmodel.koinViewModel

/** Layar tipis: hanya menampilkan state dan meneruskan aksi ke ViewModel. */
@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel = koinViewModel(),
    modifier: Modifier = Modifier,
) {
    val state by vm.uiState.collectAsState()

    Column(modifier.fillMaxWidth().padding(16.dp)) {
        Text("Laporan baru", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.padding(4.dp))

        OutlinedTextField(
            value = state.judul,
            onValueChange = vm::ubahJudul,
            label = { Text("Judul") },
            modifier = Modifier.fillMaxWidth().testTag("kolomJudul"),
        )
        OutlinedTextField(
            value = state.lokasi,
            onValueChange = vm::ubahLokasi,
            label = { Text("Lokasi") },
            modifier = Modifier.fillMaxWidth().testTag("kolomLokasi"),
        )

        state.pesan?.let {
            Text(it, color = MaterialTheme.colorScheme.primary)
        }

        Button(
            onClick = vm::kirim,
            enabled = state.bisaKirim,
            modifier = Modifier.padding(top = 8.dp).testTag("tombolKirim"),
        ) {
            Text("Kirim")
        }
    }
}

