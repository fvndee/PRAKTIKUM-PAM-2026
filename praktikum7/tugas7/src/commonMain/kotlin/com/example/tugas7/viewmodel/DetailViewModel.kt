package com.example.tugas7.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugas7.data.PenyimpananLaporan
import com.example.tugas7.model.Laporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/**
 * Tiga keadaan layar detail, bukan `Laporan?`.
 * `null` hanya bisa berarti satu hal; di sini "belum selesai memuat" dan
 * "memang tidak ada" adalah dua hal berbeda yang perlu tampilan berbeda.
 */
sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data object TidakDitemukan : DetailUiState
    data class Ada(val laporan: Laporan) : DetailUiState
}

/**
 * Detail memuat datanya sendiri dari id, bukan menerima objek dari layar daftar.
 * Dengan begitu layar tetap benar walau dibuka dari deep link atau setelah
 * proses aplikasi dibunuh dan dipulihkan.
 */
class DetailViewModel(private val id: Int) : ViewModel() {
    val uiState: StateFlow<DetailUiState> =
        PenyimpananLaporan.pantau(id)
            .map { laporan ->
                if (laporan == null) DetailUiState.TidakDitemukan else DetailUiState.Ada(laporan)
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = DetailUiState.Memuat,
            )
}


