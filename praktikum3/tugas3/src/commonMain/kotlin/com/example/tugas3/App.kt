package com.example.tugas3

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas3.ui.SapaPelapor
import com.example.tugas3.ui.components.TombolAksi

@Composable
fun LaporKampusApp() {
    MaterialTheme {
        Surface {
            Column(modifier = Modifier.padding(16.dp)) {
                SapaPelapor(nama = "Rina")
                Spacer(Modifier.height(12.dp))
                TombolAksi(onKirim = {}, onSimpanDraf = {}, onBatal = {})
            }
        }
    }
}
