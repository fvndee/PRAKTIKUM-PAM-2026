package com.example.tugas10.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugas10.data.AsistenLaporan
import com.example.tugas10.data.SaranLaporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface AsistenUiState {
    data object Kosong : AsistenUiState
    data class Saran(val saran: SaranLaporan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}

class AsistenViewModel(
    private val asisten: AsistenLaporan,
) : ViewModel() {

    private val _ui = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val ui: StateFlow<AsistenUiState> = _ui.asStateFlow()

    fun minta(isi: String) {
        _ui.value = AsistenUiState.Kosong
        viewModelScope.launch {
            try {
                val hasil = asisten.sarankan(isi).getOrThrow()
                _ui.value = AsistenUiState.Saran(hasil)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _ui.value = AsistenUiState.Gagal(e.message ?: "Asisten gagal")
            }
        }
    }
}
