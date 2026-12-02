# Tugas Praktikum 2 — Model Data, Coroutines, dan Flow

Tiap pertanyaan punya commit sendiri. Tautan di bawah mengarah ke commit yang mengubah jawabannya.

| Bagian | No | Pertanyaan | Commit |
|---|---|---|---|
| 1 | 1 | Ketik ulang `Laporan`, `StatusLaporan`, `label()`, `ringkas()` | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/5436aac |
| 1 | 2 | Tambah `Ditolak(alasan)`, catat error, perbaiki | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/fe5bc87 |
| 1 | 3 | `adaFoto()` tanpa `!!` | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/cc252e4 |
| 1 | 4 | Model data tema kelompok + kolom nullable | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/28c4052 |
| 2 | 1 | `delay(1500)`, tebak lalu ukur berurutan vs bersamaan | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/6980b07 |
| 2 | 2 | `async { }.await()` satu baris, kenapa 1800 ms | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/66606c5 |
| 2 | 3 | `muatDetail` dengan `withContext(Dispatchers.IO)` | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/1a2a6dd |
| 3 | 1 | `aliran.collect { }` dua kali berturut-turut | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/788d2ab |
| 3 | 2 | Tukar `filter`/`map`, perbaiki, jelaskan | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/7852af3 |
| 3 | 3 | `SumberLaporanPalsu.pantau` tiga status | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/7f4cbb1 |

## Struktur

```
praktikum2/tugas2/
├── build.gradle.kts                   modul JVM, coroutines-core 1.8.0
├── jawaban/                           satu berkas per pertanyaan (10)
└── src/commonMain/kotlin/com/example/tugas2/
    ├── Main.kt                        program bukti (cetak ke konsol)
    ├── model/
    │   ├── Laporan.kt                 data class entitas utama
    │   ├── StatusLaporan.kt           sealed class 4 status
    │   ├── LaporanExt.kt              label(), ringkas(), adaFoto()
    │   └── Ruang.kt                   entitas pendukung
    └── data/
        ├── LaporanSumber.kt           ambilLaporan, ambilRiwayat, pantauStatus
        ├── MuatDetail.kt              withContext(Dispatchers.IO)
        └── Sumber.kt                  interface Sumber<T> + SumberLaporanPalsu
```

## Cara menjalankan

```bash
cd praktikum2
JAVA_HOME="C:\Program Files\Android\Android Studio\jbr" ./gradlew :tugas2:run
```

Keluaran konsol lengkap ada di tiap berkas `jawaban/`. Angka waktu diukur di mesin ini; jitter ±20 ms normal.
