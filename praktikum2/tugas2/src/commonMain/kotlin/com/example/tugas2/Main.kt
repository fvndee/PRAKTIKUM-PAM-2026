package com.example.tugas2

import com.example.tugas2.data.pantauStatus
import com.example.tugas2.model.StatusLaporan
import com.example.tugas2.model.label
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    println("-- Q2: urutan SALAH (map lalu filter) tidak bisa dipakai --")
    println("   filter menerima String, bukan StatusLaporan")
    println()

    println("-- Q2: urutan BENAR (filter lalu map) --")
    pantauStatus(7)
        .filter { it !is StatusLaporan.Baru }
        .map { it.label() }
        .onEach { println("  log: $it") }
        .collect { println("  notifikasi: $it") }
}
