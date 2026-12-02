package com.example.tugas2.data

import com.example.tugas2.model.Laporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

suspend fun muatDetail(id: Int): Laporan = withContext(Dispatchers.IO) {
    ambilLaporan(id)
}
