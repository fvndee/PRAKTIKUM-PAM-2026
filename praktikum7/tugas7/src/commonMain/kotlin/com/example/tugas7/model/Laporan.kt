package com.example.tugas7.model

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val deskripsi: String,
    val status: String = "Baru",
)

/**
 * Satu data class untuk seluruh layar form (slide hal. 19).
 * Semua nilai punya bawaan, dan `bisaKirim` dihitung dari nilai lain —
 * tidak disimpan terpisah, jadi tidak mungkin "tombol aktif padahal judul kosong".
 */
data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val pesan: String? = null,
) {
    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 && lokasi.isNotBlank() && deskripsi.isNotBlank()

    /** Pesan galat judul; null bila judul kosong (belum diisi) atau sudah valid. */
    val galatJudul: String?
        get() = if (judul.isNotBlank() && judul.trim().length < 3) "Judul minimal 3 huruf" else null
}


