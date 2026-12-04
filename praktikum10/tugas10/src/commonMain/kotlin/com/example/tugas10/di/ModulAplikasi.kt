package com.example.tugas10.di

import com.example.tugas10.data.AsistenLaporan
import com.example.tugas10.data.AsistenPalsu
import com.example.tugas10.data.Sumber
import com.example.tugas10.data.SumberLaporanPalsu
import com.example.tugas10.model.Laporan
import com.example.tugas10.viewmodel.AsistenViewModel
import com.example.tugas10.viewmodel.FormLaporanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/**
 * Satu tempat merakit dependensi. Urutan: data dulu, lalu ViewModel.
 * `single` = satu objek untuk seluruh aplikasi; `viewModel` = ikut umur layar.
 */
val dataModule = module {
    single<Sumber<Laporan>> { SumberLaporanPalsu() }
    single<AsistenLaporan> { AsistenPalsu() }
}

val uiModule = module {
    viewModel { FormLaporanViewModel(get()) }
    viewModel { AsistenViewModel(get()) }
}
