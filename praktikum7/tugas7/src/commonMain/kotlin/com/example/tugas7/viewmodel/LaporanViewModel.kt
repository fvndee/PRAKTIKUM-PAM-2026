package com.example.tugas7.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.tugas7.data.ApiLaporan
import com.example.tugas7.data.SumberLaporanOffline
import com.example.tugas7.data.createHttpClient
import com.example.tugas7.data.keLaporan
import com.example.tugas7.data.pesanUntuk
import com.example.tugas7.db.LaporKampusDb
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class LaporanViewModel(db: LaporKampusDb) : ViewModel() {
    private val sumber = SumberLaporanOffline(db, ApiLaporan(createHttpClient()))
    val queryDemo = sumber
    val simpanLaporan: suspend (com.example.tugas7.model.Laporan) -> Unit = { laporan ->
        // id baris baru = id terbesar + 1; jangan pakai timestamp (meluap jadi Int).
        val id = (db.laporanQueries.semua().executeAsList().maxOfOrNull { it.id } ?: 0L) + 1
        db.laporanQueries.simpan(
            id, laporan.judul, laporan.lokasi,
            laporan.deskripsi, laporan.status, null,
        )
    }
    val laporan = db.laporanQueries.semua().asFlow()
        .mapToList(Dispatchers.Default)
        .map { it.map { row -> row.keLaporan() } }
    private val _pesan = MutableStateFlow<String?>(null)
    val pesan: StateFlow<String?> = _pesan.asStateFlow()

    init { if (db.laporanQueries.semua().executeAsList().isEmpty()) segarkan() }

    fun segarkan() {
        viewModelScope.launch {
            try {
                sumber.segarkan()
                _pesan.value = null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _pesan.value = "${pesanUntuk(e)} Menampilkan data terakhir yang tersimpan."
            }
        }
    }
}

