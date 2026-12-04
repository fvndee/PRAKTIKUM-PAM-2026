# Bagian 2 Q1 - Fake `Sumber<Laporan>`

`commonMain/data/Sumber.kt` adalah kontrak yang sama seperti minggu lalu
(`semua`, `ambil`, `pantau`, `kirim`). Dua implementasi:

| Kelas | Source set | Untuk |
| --- | --- | --- |
| `SumberLaporanPalsu` | `commonMain` | aplikasi demo, in-memory |
| `SumberUji` | `commonTest` | test |

`SumberUji` memenuhi tiga sifat fake:

| Sifat | Di `SumberUji` |
| --- | --- |
| Cepat | tanpa jaringan, tanpa `delay` |
| Bisa diatur | `var gagal = false`; saat `true`, `kirim` melempar `IllegalStateException("internet kampus mati")` |
| Bisa diperiksa | `val terkirim: MutableList<Laporan>` |

`kirim` memberi id `terkirim.size + 1`, jadi test bisa memastikan laporan baru
masuk dan id-nya benar. Dua test kecil menjaga fake itu sendiri
(`SumberUjiTest`): kirim menambah isi, dan `gagal = true` membuat pengiriman
melempar error tanpa menambah isi.

Hasil `:desktopTest`: `SumberUjiTest tests=2 fail=0`,
`FormLaporanUiStateTest tests=4 fail=0`.
