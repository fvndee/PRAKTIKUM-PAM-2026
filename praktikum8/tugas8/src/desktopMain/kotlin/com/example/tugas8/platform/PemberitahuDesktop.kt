package com.example.tugas8.platform

class PemberitahuDesktop : Pemberitahu {
    override fun tampilkan(judul: String, isi: String) {
        println("[Notifikasi] $judul: $isi")
    }
}
