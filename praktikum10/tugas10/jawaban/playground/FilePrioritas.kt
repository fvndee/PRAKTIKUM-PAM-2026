package com.example.tugas10.playground

/*
 * Salin ke play.kotlinlang.org. Server mengirim prioritas sebagai teks;
 * biasanya angka, tetapi satu laporan berisi "tinggi".
 */

data class LaporanDto(val id: Int, val prioritas: String)
data class Laporan(val id: Int, val prioritas: Int)

fun LaporanDto.keLaporan() = Laporan(id, prioritas.toInt())

fun muat(dto: LaporanDto): Laporan = try {
    dto.keLaporan()
} catch (e: NumberFormatException) {
    throw IllegalStateException("Gagal memuat ${dto.id}", e)
}

fun main() {
    val dariServer = listOf(
        LaporanDto(1, "2"),
        LaporanDto(7, "tinggi"),
        LaporanDto(9, "1"),
    )
    for (dto in dariServer) println("Siap: ${muat(dto)}")
}
