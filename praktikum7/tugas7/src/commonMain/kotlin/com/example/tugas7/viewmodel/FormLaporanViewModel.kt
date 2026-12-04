package com.example.tugas7.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugas7.data.SumberLaporanOffline
import com.example.tugas7.model.FormLaporanUiState
import com.example.tugas7.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel(
    private val sumber: SumberLaporanOffline,
    private val simpanLaporan: suspend (Laporan) -> Unit,
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    init {
        sumber.ambilDraf()?.let { draf ->
            _uiState.value = FormLaporanUiState(
                judul = draf.judul,
                lokasi = draf.lokasi,
                deskripsi = draf.deskripsi,
            )
        }
        viewModelScope.launch(Dispatchers.Default) {
            _uiState.debounce(500).collect { state ->
                if (state.judul.isBlank() && state.lokasi.isBlank() && state.deskripsi.isBlank()) {
                    sumber.hapusDraf()
                } else {
                    sumber.simpanDraf(state.judul, state.lokasi, state.deskripsi)
                }
            }
        }
    }

    fun ubahJudul(teks: String) = _uiState.update { it.copy(judul = teks, pesan = null) }
    fun ubahLokasi(teks: String) = _uiState.update { it.copy(lokasi = teks, pesan = null) }
    fun ubahDeskripsi(teks: String) = _uiState.update { it.copy(deskripsi = teks, pesan = null) }
    fun kosongkan() { _uiState.value = FormLaporanUiState() }

    fun kirim() {
        val state = _uiState.value
        if (!state.bisaKirim) {
            _uiState.update { it.copy(pesan = "Lengkapi judul, lokasi, dan deskripsi") }
            return
        }
        viewModelScope.launch {
            try {
                simpanLaporan(Laporan(0, state.judul.trim(), state.lokasi.trim(), state.deskripsi.trim()))
                sumber.hapusDraf()
                _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update { it.copy(pesan = "Laporan gagal disimpan: ${e.message}") }
            }
        }
    }
}
