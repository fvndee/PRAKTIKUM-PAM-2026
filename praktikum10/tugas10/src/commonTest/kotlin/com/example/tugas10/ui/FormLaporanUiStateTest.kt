package com.example.tugas10.ui

import com.example.tugas10.model.FormLaporanUiState
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FormLaporanUiStateTest {
    @Test
    fun formKosongTidakBisaDikirim() {
        val state = FormLaporanUiState()   // Arrange
        val hasil = state.bisaKirim        // Act
        assertFalse(hasil)                 // Assert
    }

    @Test
    fun judulDanLokasiTerisiBisaDikirim() {
        val state = FormLaporanUiState(
            judul = "AC mati",
            lokasi = "GKU 1 R201",
        )

        val hasil = state.bisaKirim

        assertTrue(hasil)
    }

    @Test
    fun judulHanyaSpasiTidakBisaDikirim() {
        val state = FormLaporanUiState(
            judul = "   ",
            lokasi = "GKU 1 R201",
        )

        val hasil = state.bisaKirim

        assertFalse(hasil)
    }

    @Test
    fun sedangMengirimTidakBisaLagi() {
        val state = FormLaporanUiState(
            judul = "AC mati",
            lokasi = "GKU 1 R201",
            sedangMengirim = true,
        )

        val hasil = state.bisaKirim

        assertFalse(hasil)
    }
}
