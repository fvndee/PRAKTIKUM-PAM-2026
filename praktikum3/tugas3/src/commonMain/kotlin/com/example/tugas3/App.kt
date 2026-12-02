package com.example.tugas3

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tugas3.data.contohLaporan
import com.example.tugas3.data.laporanAktifTerbaru
import com.example.tugas3.model.Laporan
import com.example.tugas3.model.StatusLaporan
import com.example.tugas3.ui.SapaPelapor
import com.example.tugas3.ui.components.BarisLokasi
import com.example.tugas3.ui.components.BarisLokasiTanpaWeight
import com.example.tugas3.ui.components.KartuLaporan
import com.example.tugas3.ui.components.PerbandinganModifier
import com.example.tugas3.ui.components.TombolAksi
import com.example.tugas3.ui.screen.LayarDaftar

@Composable
fun LaporKampusApp() {
    MaterialTheme {
        LayarDaftar(
            semua = laporanAktifTerbaru(contohLaporan).take(20),
            onPilih = {},
        )
    }
}

/** Halaman bukti per bagian; dipilih lewat --bagian atau intent "bagian". */
@Composable
fun HalamanLatihan(bagian: Int) {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .padding(16.dp),
            ) {
                when (bagian) {
                    1 -> Bagian1()
                    2 -> Bagian2()
                    else -> Bagian3()
                }
            }
        }
    }
}

@Composable
private fun Bagian1() {
    Text("Bagian 1 - Berpikir deklaratif", fontWeight = FontWeight.Bold, fontSize = 18.sp)
    Spacer(Modifier.height(10.dp))
    SapaPelapor(nama = "Rina")
    Spacer(Modifier.height(4.dp))
    Text("SapaPelapor(nama = \"Rina\") dipanggil dari App()", color = Color.Gray)
    Spacer(Modifier.height(20.dp))
    Text("TombolAksi: Button, OutlinedButton, TextButton", fontWeight = FontWeight.SemiBold)
    Spacer(Modifier.height(8.dp))
    TombolAksi(onKirim = {}, onSimpanDraf = {}, onBatal = {})
}

@Composable
private fun Bagian2() {
    Text("Bagian 2 - Column, Row, Box, Modifier", fontWeight = FontWeight.Bold, fontSize = 18.sp)
    Spacer(Modifier.height(12.dp))
    IsiAlignment()
    Spacer(Modifier.height(20.dp))
    Text("weight(2f) lokasi / weight(1f) waktu", fontWeight = FontWeight.SemiBold)
    BarisLokasi(lokasi = "GKU 1 R201", waktu = "08.40")
    Spacer(Modifier.height(12.dp))
    Text("tanpa weight", fontWeight = FontWeight.SemiBold)
    BarisLokasiTanpaWeight(lokasi = "GKU 1 R201", waktu = "08.40")
    Spacer(Modifier.height(20.dp))
    Text("Urutan Modifier", fontWeight = FontWeight.SemiBold)
    Spacer(Modifier.height(8.dp))
    PerbandinganModifier()
}

@Composable
private fun Bagian3() {
    Text("Bagian 3 - Komponen dan LazyColumn", fontWeight = FontWeight.Bold, fontSize = 18.sp)
    Spacer(Modifier.height(12.dp))
    KartuLaporan(
        Laporan(7, "Proyektor mati", "GKU 1 R201", "foto.jpg", StatusLaporan.Diproses("Pak Joko")),
    )
    Spacer(Modifier.height(8.dp))
    KartuLaporan(
        Laporan(8, "AC tidak dingin", "Lab TI 2", null, StatusLaporan.Baru),
        ringkas = true,
    )
    Spacer(Modifier.height(8.dp))
    KartuLaporan(
        Laporan(9, "Kursi patah", "GKU 1 R201", null, StatusLaporan.Ditolak("salah ruang")),
        ringkas = true,
    )
}
