package com.example.tugas10.ui

import com.example.tugas10.data.SumberUji
import com.example.tugas10.viewmodel.FormLaporanViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class FormLaporanViewModelTest {
    private val sumber = SumberUji()

    @BeforeTest
    fun mulai() = Dispatchers.setMain(StandardTestDispatcher())

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    @Test
    fun kirimBerhasilMengosongkanForm() = runTest {
        val vm = FormLaporanViewModel(sumber)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")
        vm.kirim()
        advanceUntilIdle()

        assertEquals(1, sumber.terkirim.size)
        assertEquals("", vm.uiState.value.judul)
        assertEquals("Laporan terkirim", vm.uiState.value.pesan)
    }

    @Test
    fun kirimGagalMempertahankanIsiDanPesan() = runTest {
        sumber.gagal = true
        val vm = FormLaporanViewModel(sumber)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")
        vm.kirim()
        advanceUntilIdle()

        assertEquals(0, sumber.terkirim.size)
        assertEquals("AC mati", vm.uiState.value.judul)
        assertTrue(vm.uiState.value.pesan?.contains("internet kampus mati") == true)
        assertEquals(false, vm.uiState.value.sedangMengirim)
    }
}

