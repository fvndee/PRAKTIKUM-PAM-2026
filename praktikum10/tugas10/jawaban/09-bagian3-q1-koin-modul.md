# Bagian 3 Q1 - `dataModule`, `uiModule`, dan `KoinApplication`

`commonMain/di/ModulAplikasi.kt`:

```kotlin
val dataModule = module {
    single<Sumber<Laporan>> { SumberLaporanPalsu() }
    single<AsistenLaporan> { AsistenPalsu() }
}

val uiModule = module {
    viewModel { FormLaporanViewModel(get()) }
    viewModel { AsistenViewModel(get()) }
}
```

| Kata | Arti |
| --- | --- |
| `single` | satu objek untuk seluruh aplikasi |
| `factory` | objek baru setiap kali diminta |
| `viewModel` | ViewModel yang ikut umur layar |
| `get()` | Koin mencari objek bertipe yang dibutuhkan |

Dipasang di `App.kt`:

```kotlin
KoinApplication(application = { modules(dataModule, uiModule) }) {
    LaporKampusApp()
}
```

Sebelumnya semua kelas dirakit di `App.kt` (`remember { buatClient() }`,
`SumberLaporanJaringan(...)`, lalu `viewModel { FormLaporanViewModel(sumber) }`).
Sekarang `App.kt` cuma menyebut dua modul; urutan perakitan diserahkan ke Koin.
ViewModel tetap menerima dependensi lewat konstruktor — yang berubah hanya siapa
yang memanggil konstruktornya.

Build `:assembleDebug`, `:desktopJar`, dan `:desktopTest` lulus setelah modul
dipasang.
