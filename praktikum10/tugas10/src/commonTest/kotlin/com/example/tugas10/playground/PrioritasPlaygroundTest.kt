package com.example.tugas10.playground

import kotlin.test.Test
import kotlin.test.assertEquals

/** Menjalankan logika FilePrioritas.kt dan merekam apa yang tercetak. */
class PrioritasPlaygroundTest {
    private data class Dto(val id: Int, val prioritas: String)
    private data class Model(val id: Int, val prioritas: Int)

    private fun keLaporan(dto: Dto) = Model(dto.id, dto.prioritas.toInt())

    private fun muat(dto: Dto): Model = try {
        keLaporan(dto)
    } catch (e: NumberFormatException) {
        throw IllegalStateException("Gagal memuat ${dto.id}", e)
    }

    private fun jalankan(prioritasBermasalah: String): List<String> {
        val keluaran = mutableListOf<String>()
        val dariServer = listOf(Dto(1, "2"), Dto(7, prioritasBermasalah), Dto(9, "1"))
        for (dto in dariServer) {
            try {
                keluaran += "Siap: ${muat(dto)}"
            } catch (e: Exception) {
                keluaran += "Berhenti: ${e.message}"
                break
            }
        }
        return keluaran
    }

    @Test
    fun prioritasTinggiMenghentikanSebelumLaporanKetiga() {
        assertEquals(
            listOf("Siap: Model(id=1, prioritas=2)", "Berhenti: Gagal memuat 7"),
            jalankan("tinggi"),
        )
    }

    @Test
    fun prioritasKosongJugaMenghentikanProgram() {
        assertEquals(
            listOf("Siap: Model(id=1, prioritas=2)", "Berhenti: Gagal memuat 7"),
            jalankan(""),
        )
    }
}
