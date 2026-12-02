package com.example.tugas3.data

import com.example.tugas3.model.Laporan
import com.example.tugas3.model.StatusLaporan

private val masalah = listOf(
    "Proyektor mati",
    "AC tidak dingin",
    "Kursi patah",
    "Lampu kelas putus",
    "Pintu lab macet",
    "Wifi lemot",
    "Keran bocor",
    "Papan tulis kotor",
)

val contohLaporan: List<Laporan> = (1..200).map { i ->
    val status = when {
        i % 7 == 0 -> StatusLaporan.Baru
        i % 11 == 0 -> StatusLaporan.Ditolak("salah ruang")
        i % 5 == 0 -> StatusLaporan.Selesai("sudah diperbaiki")
        i % 3 == 0 -> StatusLaporan.Diproses("Pak Joko")
        else -> StatusLaporan.Baru
    }
    Laporan(
        id = i,
        judul = masalah[(i - 1) % masalah.size] + " #$i",
        lokasi = if (i % 2 == 0) "GKU 1 R201" else "Lab TI 2",
        fotoUrl = if (i % 4 == 0) null else "foto$i.jpg",
        status = status,
    )
}

/** Hanya yang belum Selesai, id terbesar (= terbaru) di atas. */
fun laporanAktifTerbaru(semua: List<Laporan>): List<Laporan> =
    semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }
