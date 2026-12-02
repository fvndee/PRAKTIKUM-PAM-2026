package com.example.tugas2

import com.example.tugas2.data.ambilLaporan
import com.example.tugas2.data.ambilRiwayat
import com.example.tugas2.data.muatDetail
import com.example.tugas2.data.pantauStatus
import com.example.tugas2.model.Laporan
import com.example.tugas2.model.Ruang
import com.example.tugas2.model.StatusLaporan
import com.example.tugas2.model.adaFoto
import com.example.tugas2.model.label
import com.example.tugas2.model.ringkas
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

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

    println()
    println("BAGIAN 2 - COROUTINES")

    println("-- berurutan --")
    val urut = measureTimeMillis {
        val laporan = ambilLaporan(7)
        println("laporan : selesai di t = 1000 ms (${laporan.judul})")
        val riwayat = ambilRiwayat(7)
        println("riwayat : selesai setelah laporan (${riwayat.size} entri)")
    }
    println("total   : $urut ms")

    println()
    println("-- bersamaan (async) --")
    val serentak = measureTimeMillis {
        val (laporan, riwayat) = coroutineScope {
            val l = async { ambilLaporan(7) }
            val r = async { ambilRiwayat(7) }
            l.await() to r.await()
        }
        println("laporan : ${laporan.ringkas()}")
        println("riwayat : $riwayat")
    }
    println("total   : $serentak ms")

    println()
    println("-- async { }.await() satu baris (salah) --")
    val satuBaris = measureTimeMillis {
        val laporan = async { ambilLaporan(7) }.await()
        val riwayat = async { ambilRiwayat(7) }.await()
        println("laporan : ${laporan.ringkas()} / riwayat: ${riwayat.size} entri")
    }
    println("total   : $satuBaris ms")

    println()
    println("-- muatDetail (withContext Dispatchers.IO) --")
    val detail = muatDetail(7)
    println("detail  : ${detail.judul}")

    println()
    println("BAGIAN 3 - FLOW")

    println("-- Q1: aliran.collect {} dua kali berturut-turut --")
    val aliran = pantauStatus(7)
    val lama1 = measureTimeMillis {
        println("collect #1 mulai")
        aliran.collect { status -> println("  #1 ${status.label()}") }
        println("collect #1 selesai")
    }
    val lama2 = measureTimeMillis {
        println("collect #2 mulai")
        aliran.collect { status -> println("  #2 ${status.label()}") }
        println("collect #2 selesai")
    }
    println("lama collect #1: $lama1 ms")
    println("lama collect #2: $lama2 ms")
}
