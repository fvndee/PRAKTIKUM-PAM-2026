package com.example.tugas6.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugas6.data.ApiLaporan
import com.example.tugas6.data.SumberLaporanJaringan
import com.example.tugas6.data.createHttpClient
import com.example.tugas6.data.pesanUntuk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LaporanViewModel : ViewModel() {
    /** Dibagi ke FormLaporanViewModel supaya form mengirim lewat jalur yang sama. */
    val sumber = SumberLaporanJaringan(ApiLaporan(createHttpClient()))
    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState: StateFlow<DaftarUiState> = _uiState.asStateFlow()

    init { muat() }

    fun muat() {
        viewModelScope.launch {
            _uiState.value = DaftarUiState.Memuat
            _uiState.value = try {
                val hasil = sumber.semua()
                if (hasil.isEmpty()) DaftarUiState.Kosong else DaftarUiState.Berhasil(hasil)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                DaftarUiState.Gagal(pesanUntuk(e))
            }
        }
    }
}
