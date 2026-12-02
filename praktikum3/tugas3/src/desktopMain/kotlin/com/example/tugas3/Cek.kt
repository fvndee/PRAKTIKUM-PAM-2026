package com.example.tugas3

import com.example.tugas3.ext.ulangi

/** Bukti `ulangi` versi sendiri: indeks 0..kali-1, urut, tepat sebanyak kali. */
fun cekUlangi() {
    val terlihat = mutableListOf<Int>()
    ulangi(3) { i -> terlihat += i }
    check(terlihat == listOf(0, 1, 2)) { "ulangi(3) harus 0,1,2 tapi $terlihat" }

    val nol = mutableListOf<Int>()
    ulangi(0) { i -> nol += i }
    check(nol.isEmpty()) { "ulangi(0) harus tidak memanggil aksi" }

    var jumlah = 0
    ulangi(5) { jumlah++ }
    check(jumlah == 5) { "ulangi(5) harus 5 kali, tapi $jumlah" }

    println("cekUlangi OK: ${terlihat}")
}
