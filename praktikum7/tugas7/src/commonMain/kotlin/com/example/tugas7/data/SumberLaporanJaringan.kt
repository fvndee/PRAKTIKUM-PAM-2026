package com.example.tugas7.data

import com.example.tugas7.model.Laporan
import com.example.tugas7.model.LaporanDto
import com.example.tugas7.model.keLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberLaporanJaringan(
    private val api: ApiLaporan,
) : Sumber<Laporan> {
    override suspend fun semua() = api.semua().map { it.keLaporan() }
    override suspend fun ambil(id: Int) = api.satu(id).keLaporan()
    override fun pantau(id: Int): Flow<Laporan> = flow { emit(ambil(id)) }
    override suspend fun kirim(data: Laporan) = api.tambah(
        LaporanDto(data.id, data.judul, data.deskripsi, 1),
    ).keLaporan()
}

