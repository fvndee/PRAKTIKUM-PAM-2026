package com.example.tugas7.data

import com.example.tugas7.model.Laporan
import com.example.tugas7.model.LaporanDto
import com.example.tugas7.model.keLaporan

class RemoteLaporanRepository(
    private val api: ApiLaporan,
) {
    suspend fun semua(): List<Laporan> = api.semua().map { it.keLaporan() }
    suspend fun satu(id: Int): Laporan = api.satu(id).keLaporan()
    suspend fun kirim(laporan: Laporan): Laporan = api.tambah(
        LaporanDto(laporan.id, laporan.judul, laporan.deskripsi, 1),
    ).keLaporan()
}

