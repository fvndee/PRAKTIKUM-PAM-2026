# Tugas 10 - Testing, Dependency Injection, dan Debugging

Modul KMP (Android + Desktop) untuk Pertemuan 10: unit test, fake, UI test,
Koin, dan membaca stack trace.

## Ringkasan test (`./gradlew :desktopTest`)

| Kelas | Jumlah | Isi |
| --- | --- | --- |
| `FormLaporanUiStateTest` | 4 | `bisaKirim` (Arrange, Act, Assert) |
| `FormLaporanViewModelTest` | 2 | kirim berhasil, kirim gagal |
| `AsistenViewModelTest` | 3 | Kosong, Saran, Gagal |
| `SumberUjiTest` | 2 | fake menambah isi, `gagal` melempar error |
| `FormLaporanUiTest` | 1 | tombol Kirim aktif setelah form diisi |
| `ModulAplikasiTest` | 2 | ViewModel dirakit Koin + `stopKoin` |
| `PrioritasPlaygroundTest` | 2 | satu data rusak menghentikan daftar |

Total 16 test, semuanya lulus, tanpa emulator.

## Koin

- `di/ModulAplikasi.kt`: `dataModule` (sumber + asisten) dan `uiModule`
  (`viewModel { ... }`).
- `App.kt`: `KoinApplication(application = { modules(dataModule, uiModule) })`.
- Layar: `vm: FormLaporanViewModel = koinViewModel()`.
- Test: `startKoin { modules(uiModule, modulUji) }` + `stopKoin()`.

## Menjalankan

```bash
./gradlew :desktopTest      # semua test
./gradlew :assembleDebug    # APK Android
./gradlew :run              # aplikasi desktop
```

## Bukti

- `bukti/bagian1-q1-desktoptest.txt`, `bagian1-q2-empat-test.txt`
- `bukti/bagian1-q3-merah.txt` (isEmpty membuat dua test merah)
- `bukti/bagian2-q2-tanpa-advanceuntillidle.txt`
- `bukti/bagian3-q2-koin-viewmodel.png`, `bagian3-q2-asisten-saran.png`
- `bukti/bagian3-q3-tanpa-stopkoin.txt`

Jawaban lengkap ada di `jawaban/01..13`, potongan Playground di
`jawaban/playground/`.
