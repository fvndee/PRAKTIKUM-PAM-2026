package com.example.tugas9.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugas9.ai.AsistenLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException

/**
 * ViewModel hanya tahu [AsistenLaporan]; tidak tahu Gemini, Ktor, atau kunci API.
 */
class AsistenViewModel(private val asisten: AsistenLaporan) : ViewModel() {
    private val _ui = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val ui: StateFlow<AsistenUiState> = _ui.asStateFlow()

    fun minta(deskripsi: String) {
        if (deskripsi.isBlank()) {
            _ui.value = AsistenUiState.Gagal("Tulis deskripsi dulu.")
            return
        }
        viewModelScope.launch {
            _ui.value = AsistenUiState.Memuat
            _ui.value = asisten.sarankan(deskripsi).fold(
                onSuccess = { AsistenUiState.Saran(it) },
                onFailure = { e ->
                    if (e is CancellationException) throw e
                    // Detail error untuk pengembang, pesan pendek untuk pengguna.
                    AsistenUiState.Gagal("Saran AI belum bisa dibuat. Coba lagi.")
                },
            )
        }
    }

    fun kosongkan() {
        _ui.value = AsistenUiState.Kosong
    }
}
