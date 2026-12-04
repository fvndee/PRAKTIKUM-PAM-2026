package com.example.tugas7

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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugas7.data.ApiLaporan
import com.example.tugas7.data.DriverFactory
import com.example.tugas7.data.SumberLaporanOffline
import com.example.tugas7.data.createHttpClient
import com.example.tugas7.db.LaporKampusDb
import com.example.tugas7.model.Laporan
import com.example.tugas7.ui.screens.FormLaporanScreen
import com.example.tugas7.viewmodel.FormLaporanViewModel
import com.example.tugas7.viewmodel.LaporanViewModel
import com.example.tugas7.viewmodel.QueryDemoViewModel

@Composable
fun Tugas7App(driverFactory: DriverFactory) {
    val db = androidx.compose.runtime.remember(driverFactory) {
        LaporKampusDb(driverFactory.createDriver())
    }
    val vm: LaporanViewModel = viewModel(key = "laporan") { LaporanViewModel(db) }
    val sumber = androidx.compose.runtime.remember(db) { SumberLaporanOffline(db, ApiLaporan(createHttpClient())) }
    val queryDemoVm: QueryDemoViewModel = viewModel(key = "query-demo") { QueryDemoViewModel(sumber) }
    val queryDemo by queryDemoVm.hasil.collectAsState(emptyList())
    val formVm: FormLaporanViewModel = viewModel(key = "form") {
        FormLaporanViewModel(sumber) { laporan ->
            db.laporanQueries.simpan(
                System.currentTimeMillis(), laporan.judul, laporan.lokasi,
                laporan.deskripsi, laporan.status, null,
            )
        }
    }
    val laporan by vm.laporan.collectAsState(emptyList())
    val pesan by vm.pesan.collectAsState()

    MaterialTheme {
        Column(Modifier.fillMaxSize().padding(16.dp)) {
            Text("Laporan offline-first", style = MaterialTheme.typography.headlineSmall)
            Text("Uji query SQLDelight:")
            queryDemo.forEach { Text(it) }
            FormLaporanScreen(vm = formVm)
            if (pesan != null) {
                Text(pesan!!, color = MaterialTheme.colorScheme.error)
                Button(onClick = vm::segarkan) { Text("Coba lagi") }
            }
            Spacer(Modifier.height(12.dp))
            if (laporan.isEmpty()) {
                if (pesan == null) CircularProgressIndicator()
                else Text("Belum ada laporan tersimpan.")
            } else {
                LazyColumn {
                    items(laporan, key = { it.id }) { item ->
                        Text("#${item.id} ${item.judul}", style = MaterialTheme.typography.titleMedium)
                        Text("${item.lokasi} - ${item.status}")
                        Text(item.deskripsi)
                    }
                }
            }
        }
    }
}
