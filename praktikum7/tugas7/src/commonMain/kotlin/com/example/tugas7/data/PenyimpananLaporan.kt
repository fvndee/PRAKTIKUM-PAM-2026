package com.example.tugas7.data

import com.example.tugas7.model.Laporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

/**
 * Sumber data palsu (in-memory) pengganti server/database.
 * Nanti diganti Ktor + database; ViewModel tidak perlu tahu bedanya.
 */
object PenyimpananLaporan {
    private val _laporan = MutableStateFlow(
        listOf(
            Laporan(1, "Lampu koridor mati", "Gedung A lantai 2", "Lampu depan tangga padam sejak Senin."),
            Laporan(2, "AC ruang 204 bocor", "Gedung B ruang 204", "Air menetes ke meja paling dekat jendela."),
            Laporan(3, "Proyektor tidak menyala", "Gedung A ruang 105", "Kabel sudah dicoba, tetap tidak ada gambar."),
            Laporan(4, "Kursi patah", "Perpustakaan lantai 1", "Sandaran kursi nomor 12 lepas."),
            Laporan(5, "Wifi lemot", "Gedung C lantai 3", "Sinyal penuh tapi halaman lambat dibuka."),
            Laporan(6, "Kran air rusak", "Kantin belakang", "Kran terus mengalir walau sudah ditutup."),
            Laporan(7, "Pintu kelas macet", "Gedung B ruang 301", "Gagang pintu longgar, sulit dibuka dari dalam."),
        )
    )
    val laporan: StateFlow<List<Laporan>> = _laporan.asStateFlow()

    fun tambah(laporan: Laporan) {
        _laporan.update { it + laporan }
    }

    fun idBerikutnya(): Int = (_laporan.value.maxOfOrNull { it.id } ?: 0) + 1

    fun ubahStatus(id: Int, status: String) {
        _laporan.update { daftar ->
            daftar.map { if (it.id == id) it.copy(status = status) else it }
        }
    }

    /**
     * Aliran satu laporan, dipakai layar detail yang memuat datanya sendiri.
     * `delay` meniru panggilan jaringan supaya keadaan "memuat" sempat terlihat.
     */
    fun pantau(id: Int): Flow<Laporan?> = flow {
        delay(1500)
        emitAll(_laporan.map { daftar -> daftar.find { it.id == id } })
    }
}


