package com.example.tugas8.platform

/** Kebutuhan: beri kabar ke pengguna. Caranya ditentukan tiap platform. */
interface Pemberitahu {
    fun tampilkan(judul: String, isi: String)
}
