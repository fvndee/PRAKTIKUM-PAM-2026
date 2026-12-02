package com.example.tugas3.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Tiga jenis tombol berdampingan, sesuai hierarki aksi:
 * Button (aksi utama) > OutlinedButton (aksi kedua) > TextButton (aksi ringan).
 */
@Composable
fun TombolAksi(
    onKirim: () -> Unit,
    onSimpanDraf: () -> Unit,
    onBatal: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
        Button(
            onClick = onKirim,
            modifier = Modifier.fillMaxWidth(),
        ) { Text("Kirim laporan") }

        Spacer(Modifier.height(8.dp))

        OutlinedButton(
            onClick = onSimpanDraf,
            modifier = Modifier.fillMaxWidth(),
        ) { Text("Simpan draf") }

        Spacer(Modifier.height(8.dp))

        TextButton(
            onClick = onBatal,
            modifier = Modifier.fillMaxWidth(),
        ) { Text("Batal") }
    }
}
