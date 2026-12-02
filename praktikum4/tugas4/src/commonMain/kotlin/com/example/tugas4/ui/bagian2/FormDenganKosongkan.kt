package com.example.tugas4.ui.bagian2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.tugas4.ui.components.KolomTeks

/**
 * Q2: tombol "Kosongkan" di FormLaporan.
 * Tombol itu event yang naik ke pemilik state; yang mengubah `judul`/`lokasi`
 * tetap FormLaporan, bukan tombolnya.
 */
@Composable
fun FormDenganKosongkan() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }

    KolomTeks("Judul", judul) { judul = it }
    KolomTeks("Lokasi", lokasi) { lokasi = it }

    Row(
        modifier = Modifier.padding(top = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        OutlinedButton(onClick = {
            judul = ""
            lokasi = ""
        }) { Text("Kosongkan") }
        Button(
            onClick = {},
            enabled = judul.isNotBlank() && lokasi.isNotBlank(),
        ) { Text("Kirim") }
    }
}
