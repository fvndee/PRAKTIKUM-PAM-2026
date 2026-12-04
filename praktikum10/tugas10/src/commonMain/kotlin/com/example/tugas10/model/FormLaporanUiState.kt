package com.example.tugas10.model

/**
 * Aturan tombol Kirim:
 * - judul dan lokasi tidak boleh kosong/spasi,
 * - selama pengiriman berjalan, tombol tidak boleh ditekan lagi.
 */
data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val pesan: String? = null,
    val sedangMengirim: Boolean = false,
) {
    val bisaKirim: Boolean
        get() = judul.isNotBlank() && lokasi.isNotBlank() && !sedangMengirim
}
