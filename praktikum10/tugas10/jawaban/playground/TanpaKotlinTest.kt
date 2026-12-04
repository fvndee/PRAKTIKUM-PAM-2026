package com.example.tugas10.playground

/*
 * Versi Kotlin Playground: tidak ada kotlin.test, jadi assert dibuat sendiri.
 * Salin ke play.kotlinlang.org, tekan Run.
 */

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val sedangMengirim: Boolean = false,
) {
    val bisaKirim: Boolean
        get() = judul.isNotBlank() && lokasi.isNotBlank() && !sedangMengirim
}

fun cek(nama: String, syarat: Boolean) {
    if (syarat) println("LULUS $nama") else println("GAGAL $nama")
}

fun main() {
    cek("formKosongTidakBisaDikirim", FormLaporanUiState().bisaKirim == false)
    cek(
        "judulDanLokasiTerisiBisaDikirim",
        FormLaporanUiState(judul = "AC mati", lokasi = "GKU 1 R201").bisaKirim,
    )
    cek(
        "judulHanyaSpasiTidakBisaDikirim",
        FormLaporanUiState(judul = "   ", lokasi = "GKU 1 R201").bisaKirim == false,
    )
    cek(
        "sedangMengirimTidakBisaLagi",
        FormLaporanUiState("AC mati", "GKU 1 R201", sedangMengirim = true).bisaKirim == false,
    )
}
