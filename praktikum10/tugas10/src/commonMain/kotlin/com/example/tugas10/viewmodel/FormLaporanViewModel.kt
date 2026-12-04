package com.example.tugas10.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugas10.data.Sumber
import com.example.tugas10.model.FormLaporanUiState
import com.example.tugas10.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel adalah kelas biasa: cukup panggil fungsinya, lalu periksa state.
 * Semua aturan ada di sini, layar hanya menampilkan.
 */
class FormLaporanViewModel(
    private val sumber: Sumber<Laporan>,
) : ViewModel() {

    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(teks: String) = _uiState.update { it.copy(judul = teks, pesan = null) }
    fun ubahLokasi(teks: String) = _uiState.update { it.copy(lokasi = teks, pesan = null) }
    fun ubahDeskripsi(teks: String) = _uiState.update { it.copy(deskripsi = teks, pesan = null) }

    fun kirim() {
        val state = _uiState.value
        if (!state.bisaKirim) {
            _uiState.update { it.copy(pesan = "Lengkapi judul dan lokasi") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true, pesan = null) }
            try {
                sumber.kirim(
                    Laporan(
                        id = 0,
                        judul = state.judul.trim(),
                        lokasi = state.lokasi.trim(),
                        deskripsi = state.deskripsi.trim(),
                    ),
                )
                _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Isi form dipertahankan supaya pengguna tinggal menekan Kirim lagi.
                _uiState.update {
                    it.copy(sedangMengirim = false, pesan = "Gagal: ${e.message}")
                }
            }
        }
    }
}
