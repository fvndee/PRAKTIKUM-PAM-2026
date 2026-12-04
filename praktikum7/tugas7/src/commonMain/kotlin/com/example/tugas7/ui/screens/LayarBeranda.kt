package com.example.tugas7.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas7.model.Laporan

/**
 * Beranda: daftar laporan. Klik satu kartu membuka detail lewat id.
 * Navigasi masuk sebagai lambda supaya layar tidak tahu NavController.
 */
@Composable
fun LayarBeranda(
    daftar: List<Laporan>,
    onBukaDetail: (Int) -> Unit,
    onBukaForm: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxWidth()) {
        Button(
            onClick = onBukaForm,
            modifier = Modifier.fillMaxWidth().padding(16.dp),
        ) {
            Text("Tambah laporan")
        }

        Text(
            "Daftar laporan (${daftar.size})",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 16.dp),
        )

        Spacer(Modifier.height(8.dp))

        LazyColumn {
            items(daftar, key = { it.id }) { laporan ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp)
                        .clickable { onBukaDetail(laporan.id) },
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    ),
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text("#${laporan.id} ${laporan.judul}", style = MaterialTheme.typography.titleSmall)
                        Text("${laporan.lokasi} - ${laporan.status}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}


