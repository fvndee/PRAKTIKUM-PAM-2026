# Tugas Praktikum 3 — Dasar Compose Multiplatform (LaporKampus)

Satu pertanyaan, satu commit. Tautan di bawah mengarah persis ke commit yang berisi jawabannya.

| Bagian | No | Pertanyaan | Commit |
|---|---|---|---|
| 1 | 1 | `SapaPelapor` di `commonMain/ui`, jalan di desktop + Android | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/05778c9 |
| 1 | 2 | Panggil dari fungsi biasa, catat error, perbaiki | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/24189b8 |
| 1 | 3 | `TombolAksi`: Button + OutlinedButton + TextButton | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/b3e3966 |
| 1 | 4 | `contentDescription` untuk tiga ikon | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/cf88ac2 |
| 2 | 1 | `spacedBy`, `SpaceBetween`, `Center` | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/c3a7581 |
| 2 | 2 | `weight(2f)` lokasi, `weight(1f)` waktu | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/cbac4fe |
| 2 | 3 | `LabelStatus` + `FotoLaporan`, urutan anak `Box` | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/0e8def3 |
| 2 | 4 | `padding.background.padding`, bukti emulator | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/b0d10a0 |
| 3 | 1 | `KartuLaporan` dengan `ringkas` + `onKlik` | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/be2a544 |
| 3 | 2 | Filter belum Selesai, terbaru di atas | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/4891060 |
| 3 | 3 | 200 laporan: Column+forEach vs LazyColumn | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/d5cbcdb |
| 3 | 4 | `ulangi(kali, aksi: (Int) -> Unit)` | https://github.com/fvndee/PRAKTIKUM-PAM-2026/commit/951ded9 |

## Tangkapan layar

Android (emulator, 1080x2424):

![Daftar laporan](bukti/android-daftar.png)
![Bagian 1](bukti/android-bagian1.png)
![Bagian 2](bukti/android-bagian2.png)
![Bagian 3](bukti/android-bagian3.png)

Desktop (render ukuran ponsel):

![Alignment](bukti-desktop/android-alignment.png)
![Daftar desktop](bukti-desktop/android-daftar.png)

## Struktur

```
praktikum3/tugas3/
├── build.gradle.kts            KMP: androidTarget + desktop, Compose 1.12.1
├── jawaban/                    12 berkas, satu per pertanyaan
├── bukti/                      tangkapan emulator Android
├── bukti-desktop/              render desktop ukuran ponsel
└── src/
    ├── commonMain/kotlin/com/example/tugas3/
    │   ├── App.kt              LaporKampusApp + HalamanLatihan(1..3)
    │   ├── HalamanAlignment.kt spacedBy / SpaceBetween / Center
    │   ├── model/              Laporan, StatusLaporan, label(), ringkas()
    │   ├── data/Contoh.kt      200 laporan + laporanAktifTerbaru()
    │   ├── ext/Ulangi.kt       ulangi() versi sendiri
    │   └── ui/                 SapaPelapor, components/, screen/
    ├── androidMain/            MainActivity (intent extra "bagian")
    └── desktopMain/            Main, Render, Benchmark, Cek
```

## Menjalankan

```bash
cd praktikum3/tugas3
./gradlew :run                       # aplikasi daftar
./gradlew :run --args="--bagian=2"   # halaman bukti Bagian 2
./gradlew :run --args="--cek"        # uji ulangi()
./gradlew :run --args="--ukur"       # Column vs LazyColumn
./gradlew :run --args="--render=bukti-desktop"
./gradlew :assembleDebug             # APK Android
```

Android, tiap bagian bisa dibuka langsung:

```bash
adb shell am start -n com.example.tugas3/.MainActivity --ei bagian 1
```

## Catatan build

`tugas3` adalah build mandiri (`settings.gradle.kts` sendiri) karena root `praktikum3` memakai
Compose 1.7.1 di classpath, sedangkan modul ini butuh 1.12.1. Root `praktikum3` tidak diubah.
