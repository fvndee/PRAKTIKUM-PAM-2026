package com.example.tugas5.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas5.model.Laporan

/**
 * Beranda: daftar laporan. Klik satu kartu membuka detail lewat id.
 * Navigasi masuk sebagai lambda supaya layar tidak tahu NavController.
 */
@Composable
fun LayarBeranda(
    daftar: List<Laporan>,
    onBukaDetail: (Int) -> Unit,
    onBukaForm: () -> Unit,
    onBukaAsisten: () -> Unit,
    onBukaProfil: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedButton(onClick = onBukaAsisten, modifier = Modifier.weight(1f)) {
                Text("Asisten")
            }
            OutlinedButton(onClick = onBukaProfil, modifier = Modifier.weight(1f)) {
                Text("Profil")
            }
        }

        Button(
            onClick = onBukaForm,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        ) {
            Text("Tambah laporan")
        }

        Spacer(Modifier.height(12.dp))

        Text(
            "Daftar laporan (${daftar.size})",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 16.dp),
        )

        LazyColumn(modifier = Modifier.weight(1f)) {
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
