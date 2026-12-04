package com.example.tugas10.data

import com.example.tugas10.model.Laporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Fake untuk test: tanpa jaringan, tanpa delay, bisa dibuat gagal,
 * dan isinya bisa diperiksa lewat [terkirim].
 */
class SumberUji(
    awal: List<Laporan> = emptyList(),
) : Sumber<Laporan> {
    val terkirim: MutableList<Laporan> = awal.toMutableList()

    /** Diatur test: true membuat [kirim] melempar error. */
    var gagal: Boolean = false

    override suspend fun semua(): List<Laporan> = terkirim.toList()

    override suspend fun ambil(id: Int): Laporan = terkirim.first { it.id == id }

    override fun pantau(id: Int): Flow<Laporan> = flowOf(terkirim.first { it.id == id })

    override suspend fun kirim(data: Laporan): Laporan {
        if (gagal) error("internet kampus mati")
        val hasil = data.copy(id = terkirim.size + 1)
        terkirim += hasil
        return hasil
    }
}
