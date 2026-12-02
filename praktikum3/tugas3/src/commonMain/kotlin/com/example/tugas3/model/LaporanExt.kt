package com.example.tugas3.model

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu petugas"
    is StatusLaporan.Diproses -> "Ditangani ${petugas}"
    is StatusLaporan.Selesai -> "Selesai: ${catatan}"
    is StatusLaporan.Ditolak -> "Ditolak: ${alasan}"
}

/** Ringkas: satu baris untuk ruang sempit, mis. notifikasi. */
fun Laporan.ringkas(): String = "#${id} ${judul}, ${lokasi}"

fun Laporan.adaFoto(): Boolean = !fotoUrl.isNullOrBlank()
