package com.example.tugas3.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
        ) {
            Text(
                text = "LaporKampus",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "${semua.size} laporan aktif",
                color = Color.Gray,
            )
            Spacer(Modifier.height(12.dp))
            semua.forEach { laporan ->
                KartuLaporan(laporan = laporan, onKlik = { onPilih(laporan) })
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}
