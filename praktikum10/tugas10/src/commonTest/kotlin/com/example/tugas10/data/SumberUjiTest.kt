package com.example.tugas10.data

import com.example.tugas10.model.Laporan
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SumberUjiTest {
    @Test
    fun kirimMenambahIsiTerkirim() = runTest {
        val sumber = SumberUji()

        val hasil = sumber.kirim(Laporan(0, "AC mati", "GKU 1 R201"))

        assertEquals(1, sumber.terkirim.size)
        assertEquals(1, hasil.id)
    }

    @Test
    fun gagalBisaDiatur() = runTest {
        val sumber = SumberUji().apply { gagal = true }

        assertFailsWith<IllegalStateException> {
            sumber.kirim(Laporan(0, "AC mati", "GKU 1 R201"))
        }
        assertEquals(0, sumber.terkirim.size)
    }
}
