package com.example.tugas6.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugas6.data.Sumber
import com.example.tugas6.data.pesanUntuk
import com.example.tugas6.model.FormLaporanUiState
import com.example.tugas6.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Form mengirim lewat [Sumber], bukan lagi ke penyimpanan in-memory.
 * Layar hanya kembali setelah pesan "Laporan terkirim" muncul.
 */
class FormLaporanViewModel(private val sumber: Sumber<Laporan>) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(teks: String) = _uiState.update { it.copy(judul = teks, pesan = null) }
    fun ubahLokasi(teks: String) = _uiState.update { it.copy(lokasi = teks, pesan = null) }
    fun ubahDeskripsi(teks: String) = _uiState.update { it.copy(deskripsi = teks, pesan = null) }

    fun kosongkan() {
        _uiState.value = FormLaporanUiState()
    }

    fun kirim() {
        val state = _uiState.value
        if (!state.bisaKirim) {
            _uiState.update { it.copy(pesan = "Lengkapi judul, lokasi, dan deskripsi") }
            return
        }
        viewModelScope.launch {
            try {
                val tersimpan = sumber.kirim(
                    Laporan(
                        id = 0,
                        judul = state.judul.trim(),
                        lokasi = state.lokasi.trim(),
                        deskripsi = state.deskripsi.trim(),
                    ),
                )
                println("P6_Q3 terkirim: id=${tersimpan.id} judul=${tersimpan.judul}")
                _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Gagal: isi form dipertahankan, pengguna tinggal menekan Kirim lagi.
                _uiState.update { it.copy(pesan = pesanUntuk(e)) }
            }
        }
    }
}
