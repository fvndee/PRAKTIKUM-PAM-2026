package com.example.tugas3.ext

/** Versi kalian sendiri: ulangi aksi sebanyak kali, indeks 0..kali-1. */
fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (i in 0 until kali) aksi(i)
}
