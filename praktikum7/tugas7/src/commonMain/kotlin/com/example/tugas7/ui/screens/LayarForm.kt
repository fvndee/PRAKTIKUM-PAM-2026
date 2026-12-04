package com.example.tugas7.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas7.viewmodel.FormLaporanViewModel

/**
 * Form sebagai tujuan navigasi. `selesai` dipanggil setelah laporan tersimpan,
 * jadi layar ini tidak perlu tahu harus kembali ke mana.
 */
@Composable
fun LayarForm(
    vm: FormLaporanViewModel,
    onSelesai: () -> Unit,
    onBatal: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val state by vm.uiState.collectAsState()

    LaunchedEffect(state.pesan) {
        if (state.pesan == "Laporan terkirim") onSelesai()
    }

    Column(modifier.fillMaxWidth()) {
        FormLaporanScreen(vm = vm)
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = onBatal, modifier = Modifier.padding(horizontal = 16.dp)) {
            Text("Batal")
        }
    }
}


