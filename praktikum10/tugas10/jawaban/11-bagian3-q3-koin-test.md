# Bagian 3 Q3 - `ModulAplikasiTest` dengan `stopKoin()`

```kotlin
val modulUji = module {
    single<Sumber<Laporan>> { SumberUji() }
    single<AsistenLaporan> { AsistenGagal() }
}

class ModulAplikasiTest : KoinTest {
    @BeforeTest fun mulai() { startKoin { modules(uiModule, modulUji) } }
    @AfterTest fun selesai() = stopKoin()

    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormLaporanViewModel>()
        assertFalse(vm.uiState.value.bisaKirim)
    }

    @Test
    fun asistenViewModelDirakitKoin() {
        val vm = get<AsistenViewModel>()
        assertIs<AsistenUiState.Kosong>(vm.ui.value)
    }
}
```

`uiModule` dipakai apa adanya; hanya `dataModule` yang diganti `modulUji`.
Dengan begitu yang diuji benar-benar grafik aplikasi, bukan modul tiruan
seluruhnya.

## Percobaan: `stopKoin()` dihapus

`@AfterTest` dihapus sementara, lalu `:desktopTest`. Bukti
`bukti/bagian3-q3-tanpa-stopkoin.txt`:

```text
ModulAplikasiTest[desktop] > formViewModelDirakitKoin[desktop] FAILED
    org.koin.core.error.KoinApplicationAlreadyStartedException at ModulAplikasiTest.kt:28
14 tests completed, 1 failed
```

Test pertama lulus, test kedua gagal saat `startKoin` dipanggil lagi karena
Koin global dari test sebelumnya masih hidup. Setelah `stopKoin()` dikembalikan,
`ModulAplikasiTest tests=2 fail=0`.

Kesimpulan: `startKoin` memakai konteks global, jadi setiap test wajib
membersihkannya di `@AfterTest`.
