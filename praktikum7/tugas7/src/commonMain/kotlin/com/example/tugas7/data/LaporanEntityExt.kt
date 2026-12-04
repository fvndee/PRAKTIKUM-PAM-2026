package com.example.tugas7.data

import com.example.tugas7.db.LaporanEntity
import com.example.tugas7.model.Laporan

fun LaporanEntity.keLaporan() = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    deskripsi = deskripsi,
    status = status,
)
