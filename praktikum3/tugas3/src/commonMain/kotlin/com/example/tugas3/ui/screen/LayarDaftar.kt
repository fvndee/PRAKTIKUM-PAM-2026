package com.example.tugas3.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tugas3.model.Laporan
import com.example.tugas3.ui.components.KartuLaporan

/**
 * LazyColumn + key: hanya kartu yang terlihat yang disusun.
 * 200 laporan tetap murah; Column + forEach akan menyusun semuanya sekaligus.
 */
@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(onClick = {
                // ponytail: belum berfungsi, form laporan baru masuk minggu 4.
            }) {
                Text("+", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
        },
    ) { inner ->
        Column(modifier = Modifier.fillMaxSize().padding(inner)) {
            Text(
                text = "LaporKampus",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 16.dp, top = 16.dp),
            )
            Text(
                text = "${semua.size} laporan aktif",
                color = Color.Gray,
                modifier = Modifier.padding(start = 16.dp, bottom = 12.dp),
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(semua, key = { it.id }) { laporan ->
                    KartuLaporan(laporan = laporan, onKlik = { onPilih(laporan) })
                }
            }
        }
    }
}
