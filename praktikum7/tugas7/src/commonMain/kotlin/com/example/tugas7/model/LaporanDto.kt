package com.example.tugas7.model

import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int,
    val title: String,
    val body: String,
    val userId: Int,
)

fun LaporanDto.keLaporan() = Laporan(
    id = id,
    judul = title,
    lokasi = "User $userId",
    deskripsi = body,
    status = "Baru",
)

