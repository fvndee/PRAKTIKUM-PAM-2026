package com.example.tugas6

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugas6.ui.screens.FormLaporanScreen
import com.example.tugas6.viewmodel.DaftarUiState
import com.example.tugas6.viewmodel.FormLaporanViewModel
import com.example.tugas6.viewmodel.LaporanViewModel

@Composable
fun Tugas6App() {
    val vm: LaporanViewModel = viewModel { LaporanViewModel() }
    val formVm: FormLaporanViewModel = viewModel { FormLaporanViewModel(vm.sumber) }
    val state by vm.uiState.collectAsState()
    val formState by formVm.uiState.collectAsState()
    var tampilForm by remember { mutableStateOf(false) }

    // Form hanya kembali setelah server menerima laporan.
    LaunchedEffect(formState.pesan) {
        if (formState.pesan == "Laporan terkirim") {
            tampilForm = false
            vm.muat()
        }
    }

    MaterialTheme {
        Column(Modifier.fillMaxSize().padding(16.dp)) {
            Text("Laporan dari REST API", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            if (tampilForm) {
                FormLaporanScreen(vm = formVm)
                Button(onClick = { tampilForm = false; formVm.kosongkan() }) { Text("Batal") }
            } else {
                Button(onClick = { tampilForm = true }) { Text("Tulis laporan") }
                Spacer(Modifier.height(12.dp))
                when (val current = state) {
                    DaftarUiState.Memuat -> CircularProgressIndicator()
                    DaftarUiState.Kosong -> Text("Belum ada laporan.")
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
}
