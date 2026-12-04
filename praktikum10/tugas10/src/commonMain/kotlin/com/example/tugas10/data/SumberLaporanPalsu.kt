package com.example.tugas10.data

import com.example.tugas10.model.Laporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/** Sumber in-memory untuk aplikasi; cukup untuk demo tanpa jaringan. */
class SumberLaporanPalsu(
    awal: List<Laporan> = emptyList(),
) : Sumber<Laporan> {
    private val isi = awal.toMutableList()

    override suspend fun semua(): List<Laporan> = isi.toList()

    override suspend fun ambil(id: Int): Laporan = isi.first { it.id == id }

    override fun pantau(id: Int): Flow<Laporan> = flowOf(isi.first { it.id == id })

    override suspend fun kirim(data: Laporan): Laporan {
        val baru = data.copy(id = (isi.maxOfOrNull { it.id } ?: 0) + 1)
        isi += baru
        return baru
    }
}
