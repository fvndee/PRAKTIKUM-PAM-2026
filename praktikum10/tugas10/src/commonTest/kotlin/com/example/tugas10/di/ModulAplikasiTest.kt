package com.example.tugas10.di

import com.example.tugas10.data.AsistenLaporan
import com.example.tugas10.data.Sumber
import com.example.tugas10.data.SumberUji
import com.example.tugas10.ui.AsistenGagal
import com.example.tugas10.model.Laporan
import com.example.tugas10.viewmodel.FormLaporanViewModel
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs

val modulUji = module {
    single<Sumber<Laporan>> { SumberUji() }
    single<AsistenLaporan> { AsistenGagal() }
}

class ModulAplikasiTest : KoinTest {
    @BeforeTest
    fun mulai() {
        startKoin { modules(uiModule, modulUji) }
    }

    @AfterTest
    fun selesai() = stopKoin()

    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormLaporanViewModel>()

        assertFalse(vm.uiState.value.bisaKirim)
    }

    @Test
    fun asistenViewModelDirakitKoin() {
        val vm = get<com.example.tugas10.viewmodel.AsistenViewModel>()

        assertIs<com.example.tugas10.viewmodel.AsistenUiState.Kosong>(vm.ui.value)
    }
}



