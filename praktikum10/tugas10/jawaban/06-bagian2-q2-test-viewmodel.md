# Bagian 2 Q2 - Dua test `FormLaporanViewModel`

Setup test mengikuti pola slide:

```kotlin
@BeforeTest fun mulai() = Dispatchers.setMain(StandardTestDispatcher())
@AfterTest fun selesai() = Dispatchers.resetMain()
```

`setMain` mengganti dispatcher yang dipakai `viewModelScope` dengan dispatcher
test, sehingga coroutine di dalam ViewModel bisa dikendalikan. `runTest`
menjalankan waktu virtual, dan `advanceUntilIdle()` menjalankan semua coroutine
yang masih antre.

| Test | Yang diperiksa |
| --- | --- |
| `kirimBerhasilMengosongkanForm` | `sumber.terkirim.size == 1`, `uiState.judul == ""`, pesan `"Laporan terkirim"` |
| `kirimGagalMempertahankanIsiDanPesan` | `terkirim.size == 0`, judul tetap `"AC mati"`, pesan memuat `internet kampus mati`, `sedangMengirim == false` |

Hasil: `FormLaporanViewModelTest tests=2 fail=0`.

## Percobaan: hapus `advanceUntilIdle()`

Baris `advanceUntilIdle()` dihapus dari test pertama, lalu `:desktopTest`
dijalankan lagi. Bukti `bukti/bagian2-q2-tanpa-advanceuntillidle.txt`:

```text
FormLaporanViewModelTest[desktop] > kirimBerhasilMengosongkanForm[desktop] FAILED
    java.lang.AssertionError at FormLaporanViewModelTest.kt:27
8 tests completed, 1 failed
```

Assert yang gagal adalah `assertEquals(1, sumber.terkirim.size)`: coroutine
`viewModelScope.launch` belum sempat berjalan, jadi laporan belum terkirim saat
diperiksa. Setelah `advanceUntilIdle()` dikembalikan, test hijau lagi.

Kesimpulan: test ViewModel butuh dua hal — dispatcher test pada `Main` dan
penungguan coroutine (`advanceUntilIdle` atau `runCurrent`).
