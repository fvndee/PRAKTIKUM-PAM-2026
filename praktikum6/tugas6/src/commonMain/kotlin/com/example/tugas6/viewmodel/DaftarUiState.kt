package com.example.tugas6.viewmodel

import com.example.tugas6.model.Laporan

sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    /** Keadaan keempat (tantangan): request berhasil tetapi daftar kosong. */
    data object Kosong : DaftarUiState
    data class Berhasil(val laporan: List<Laporan>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}
