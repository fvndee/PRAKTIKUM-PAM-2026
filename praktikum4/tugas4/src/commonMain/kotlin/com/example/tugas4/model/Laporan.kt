package com.example.tugas4.model

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val deskripsi: String,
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
        get() = judul.isNotBlank() && lokasi.isNotBlank() && deskripsi.isNotBlank()
}
