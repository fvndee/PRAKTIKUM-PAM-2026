package com.example.tugas10.model

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val deskripsi: String = "",
)
