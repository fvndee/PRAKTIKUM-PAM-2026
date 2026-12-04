package com.example.tugas6

/**
 * Menerjemahkan kode status HTTP menjadi pesan singkat.
 * Cabang 3xx dipisahkan dari 2xx dan 4xx: permintaan belum gagal, tetapi
 * resource pindah alamat dan client perlu membaca header `Location`.
 */
fun artikelStatus(kode: Int): String = when {
    kode in 200..299 -> "Berhasil"
    kode in 300..399 -> "Dialihkan (pindah permanen)"
    kode in 400..499 -> "Permintaan salah"
    kode in 500..599 -> "Server bermasalah"
    else -> "Tidak dikenal"
}
