package com.example.tugas10.ui

import com.example.tugas10.data.AsistenLaporan
import com.example.tugas10.data.AsistenPalsu
import com.example.tugas10.data.SaranLaporan
import com.example.tugas10.viewmodel.AsistenUiState
import com.example.tugas10.viewmodel.AsistenViewModel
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
import kotlin.test.assertIs

class AsistenGagal : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> =
        Result.failure(IllegalStateException("kuota habis"))
}

class AsistenViewModelTest {
    @BeforeTest
    fun mulai() = Dispatchers.setMain(StandardTestDispatcher())

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    @Test
    fun awalKosong() {
        val vm = AsistenViewModel(AsistenPalsu())

        assertIs<AsistenUiState.Kosong>(vm.ui.value)
    }

    @Test
    fun asistenBerhasilMenampilkanSaran() = runTest {
        val vm = AsistenViewModel(AsistenPalsu())
        vm.minta("AC di GKU 1 R201 netes ke meja")
        advanceUntilIdle()

        assertIs<AsistenUiState.Saran>(vm.ui.value)
    }

    @Test
    fun asistenGagalMenampilkanPesan() = runTest {
        val vm = AsistenViewModel(AsistenGagal())
        vm.minta("AC di GKU 1 R201 netes ke meja")
        advanceUntilIdle()

        val state = vm.ui.value
        assertIs<AsistenUiState.Gagal>(state)
        assertEquals("kuota habis", state.pesan)
    }
}
