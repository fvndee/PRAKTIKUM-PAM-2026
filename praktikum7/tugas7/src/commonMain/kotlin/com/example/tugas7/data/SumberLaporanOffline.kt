package com.example.tugas7.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.tugas7.db.LaporKampusDb
import com.example.tugas7.model.Laporan
import com.example.tugas7.model.LaporanDto
import com.example.tugas7.model.keLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val api: ApiLaporan,
) {
    fun simpanDraf(judul: String, lokasi: String, deskripsi: String) =
        db.laporanQueries.simpanDraf(judul, lokasi, deskripsi)
    fun ambilDraf() = db.laporanQueries.ambilDraf().executeAsOneOrNull()
    fun hapusDraf() = db.laporanQueries.hapusDraf()

    suspend fun ujiSimpanDanBaca(): List<String> {
        db.transaction {
            db.laporanQueries.hapusSemua()
            db.laporanQueries.simpan(7, "AC mati", "GKU 1 R201", "Ruang panas", "Baru", null)
            db.laporanQueries.simpan(8, "Kursi patah", "GKU 2 R305", "Kaki longgar", "Baru", null)
        }
        return db.laporanQueries.semua().executeAsList().map { "#${it.id} ${it.judul} ${it.lokasi} ${it.status}" }
    }

    fun pantauSemua(): Flow<List<Laporan>> = db.laporanQueries.semua()
        .asFlow()
        .mapToList(Dispatchers.Default)
        .map { rows -> rows.map { it.keLaporan() } }

    suspend fun segarkan() {
        val dariServer: List<LaporanDto> = api.semua()
        db.transaction {
            db.laporanQueries.hapusSemua()
            dariServer.forEach { dto ->
                val laporan = dto.keLaporan()
                db.laporanQueries.simpan(
                    laporan.id.toLong(), laporan.judul, laporan.lokasi,
                    laporan.deskripsi, laporan.status, "User ${dto.userId}",
                )
            }
        }
    }
}
