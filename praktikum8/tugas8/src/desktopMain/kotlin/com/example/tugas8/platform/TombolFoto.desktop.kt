package com.example.tugas8.platform

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Desktop tidak punya kamera; hasilnya null dan laporan tetap bisa dikirim. */
@Composable
actual fun TombolFoto(onFoto: (ByteArray?) -> Unit) {
    var pesan by remember { mutableStateOf<String?>(null) }
    Column {
        Button(onClick = {
            onFoto(null)
            pesan = "Desktop tidak punya kamera. Laporan dikirim tanpa foto."
        }) {
            Text("Ambil foto bukti")
        }
        pesan?.let {
            Spacer(Modifier.height(4.dp))
            Text(it)
        }
    }
}
