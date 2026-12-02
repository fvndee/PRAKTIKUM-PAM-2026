package com.example.tugas2

import com.example.tugas2.model.Laporan
import com.example.tugas2.model.Ruang
import com.example.tugas2.model.StatusLaporan
import com.example.tugas2.model.adaFoto
import com.example.tugas2.model.label
import com.example.tugas2.model.ringkas
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    println("BAGIAN 1 - MODEL DATA")

    val a = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
    val b = a.copy(status = StatusLaporan.Diproses("Pak Joko"))

    println("a == b              : ${a == b}")
    println("a.status.label()    : ${a.status.label()}")
    println("b.status.label()    : ${b.status.label()}")
    println("a.fotoUrl?.length ?: 0 : ${a.fotoUrl?.length ?: 0}")
    println("a.ringkas()         : ${a.ringkas()}")
    println("a                   : $a")
    println("b                   : $b")
    println("a.status is Baru    : ${a.status is StatusLaporan.Baru}")
    println("b.status is Diproses: ${b.status is StatusLaporan.Diproses}")
    println("a.adaFoto()         : ${a.adaFoto()}")

    val c = a.copy(fotoUrl = "https://contoh.com/foto.jpg")
    val d = a.copy(fotoUrl = "   ")
    println("c.adaFoto()         : ${c.adaFoto()}")
    println("d.adaFoto() (spasi) : ${d.adaFoto()}")

    val ruang = Ruang("GKU 1 R201", "Gedung Kuliah Umum 1", 40, null)
    println("ruang               : $ruang")
}
