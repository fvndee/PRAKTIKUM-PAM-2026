package com.example.tugas3.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tugas3.model.StatusLaporan
import com.example.tugas3.model.label

private val warnaBaru = Color(0xFFE8D9A8)
private val warnaDiproses = Color(0xFFDDEEFF)
private val warnaSelesai = Color(0xFFDDF5DD)
private val warnaDitolak = Color(0xFFF7D9DC)

@Composable
fun LabelStatus(status: StatusLaporan, modifier: Modifier = Modifier) {
    val warna = when (status) {
        StatusLaporan.Baru -> warnaBaru
        is StatusLaporan.Diproses -> warnaDiproses
        is StatusLaporan.Selesai -> warnaSelesai
        is StatusLaporan.Ditolak -> warnaDitolak
    }
    Box(
        modifier = modifier
            .background(warna, RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp),
    ) {
        Text(text = status.label(), fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

/**
 * Box menumpuk dua anak: foto di belakang, label di atasnya.
 * Anak yang ditulis belakang digambar paling atas.
 */
@Composable
fun FotoLaporan(status: StatusLaporan, adaFoto: Boolean, modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(if (adaFoto) Color(0xFFC9C2A6) else Color(0xFFEDEDED)),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = if (adaFoto) "foto laporan" else "belum ada foto",
                color = if (adaFoto) Color(0xFF3A3423) else Color(0xFF9A9A9A),
                fontSize = 12.sp,
            )
        }
        LabelStatus(
            status = status,
            modifier = Modifier.align(Alignment.TopEnd).padding(8.dp),
        )
    }
}
