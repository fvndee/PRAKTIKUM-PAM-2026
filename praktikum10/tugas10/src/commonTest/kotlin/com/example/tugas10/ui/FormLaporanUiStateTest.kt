package com.example.tugas10.ui

import com.example.tugas10.model.FormLaporanUiState
import kotlin.test.Test
import kotlin.test.assertFalse

class FormLaporanUiStateTest {
    @Test
    fun formKosongTidakBisaDikirim() {
        val state = FormLaporanUiState()   // Arrange
        val hasil = state.bisaKirim        // Act
        assertFalse(hasil)                 // Assert
    }
}
