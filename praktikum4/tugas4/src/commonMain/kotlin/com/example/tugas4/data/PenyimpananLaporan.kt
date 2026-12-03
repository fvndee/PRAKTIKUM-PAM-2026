package com.example.tugas4.data

import com.example.tugas4.model.Laporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Sumber data palsu (in-memory) pengganti server/database.
 * Nanti diganti Ktor + database; ViewModel tidak perlu tahu bedanya.
 */
object PenyimpananLaporan {
    private val _laporan = MutableStateFlow<List<Laporan>>(emptyList())
    val laporan: StateFlow<List<Laporan>> = _laporan.asStateFlow()

    fun tambah(laporan: Laporan) {
        _laporan.update { it + laporan }
    }

    fun idBerikutnya(): Int = _laporan.value.size + 1
}
