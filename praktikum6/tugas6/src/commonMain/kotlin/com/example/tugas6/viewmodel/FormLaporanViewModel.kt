package com.example.tugas6.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugas6.data.PenyimpananLaporan
import com.example.tugas6.model.FormLaporanUiState
import com.example.tugas6.model.Laporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel: satu-satunya pemilik state form dan aturan bisnis.
 * MutableStateFlow private, StateFlow publik — layar hanya bisa membaca.
 */
class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(teks: String) = _uiState.update { it.copy(judul = teks, pesan = null) }
    fun ubahLokasi(teks: String) = _uiState.update { it.copy(lokasi = teks, pesan = null) }
    fun ubahDeskripsi(teks: String) = _uiState.update { it.copy(deskripsi = teks, pesan = null) }

    fun kosongkan() {
        _uiState.value = FormLaporanUiState()
    }

    /** Kirim hanya bila [FormLaporanUiState.bisaKirim] benar. */
    fun kirim() {
        if (!_uiState.value.bisaKirim) {
            _uiState.update { it.copy(pesan = "Lengkapi judul, lokasi, dan deskripsi") }
            return
        }
        val state = _uiState.value
        viewModelScope.launch {
            PenyimpananLaporan.tambah(
                Laporan(
                    id = PenyimpananLaporan.idBerikutnya(),
                    judul = state.judul.trim(),
                    lokasi = state.lokasi.trim(),
                    deskripsi = state.deskripsi.trim(),
                )
            )
            _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
            delay(0)
        }
    }
}

