package com.example.tugas8.platform

/**
 * Versi palsu: tidak menyentuh sistem, hanya menyimpan pesan.
 * Dipakai untuk uji dan untuk platform yang tidak punya notifikasi.
 */
class PemberitahuPalSu : Pemberitahu {
    val pesan: MutableList<String> = mutableListOf()

    override fun tampilkan(judul: String, isi: String) {
        pesan += "$judul: $isi"
    }
}
