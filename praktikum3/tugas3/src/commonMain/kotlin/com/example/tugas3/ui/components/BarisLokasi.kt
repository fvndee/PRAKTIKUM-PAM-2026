package com.example.tugas3.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/** weight(2f) vs weight(1f): dua pertiga untuk lokasi, sepertiga untuk waktu. */
@Composable
fun BarisLokasi(lokasi: String, waktu: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(
            text = lokasi,
            modifier = Modifier.weight(2f),
            style = MaterialTheme.typography.bodyMedium,
        )
        Text(
            text = waktu,
            modifier = Modifier.weight(1f),
            color = Color.Gray,
            style = MaterialTheme.typography.bodySmall,
        )
    }
}

/** Tanpa weight: semua menempel kiri, sisa ruang kosong di kanan. */
@Composable
fun BarisLokasiTanpaWeight(lokasi: String, waktu: String) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = lokasi, style = MaterialTheme.typography.bodyMedium)
            Text(text = "  $waktu", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
        }
        Spacer(Modifier.height(2.dp))
        Text(
            text = "tanpa weight: sisa ruang kosong di kanan",
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray,
        )
    }
}
