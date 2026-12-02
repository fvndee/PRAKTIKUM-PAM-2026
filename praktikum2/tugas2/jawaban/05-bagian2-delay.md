# Bagian 2 · Pertanyaan 1 — `delay(800)` → `delay(1500)`, tebak lalu ukur

## Tebakan sebelum menjalankan

| Cara | Hitungan | Perkiraan |
|---|---|---|
| Berurutan (tanpa `async`) | 1000 ms + 1500 ms | **2500 ms** |
| Bersamaan (`async`) | `max(1000, 1500)` | **1500 ms** |

Selisih 1000 ms. Yang paling lambat (`ambilRiwayat`, 1500 ms) menentukan kapan keduanya selesai, bukan jumlah keduanya.

## Hasil ukur (log mesin ini)

```
-- berurutan --
laporan : selesai di t = 1000 ms (Proyektor mati)
riwayat : selesai setelah laporan (2 entri)
total   : 2522 ms

-- bersamaan (async) --
laporan : #7 Proyektor mati, GKU 1 R201
riwayat : [Dikirim 08.10, Diterima 08.40]
total   : 1510 ms
```

2522 ms vs 1510 ms. Kelebihan ~20 ms di atas angka teoretis itu jitter JVM dan pembuatan coroutine, bukan kesalahan logika. Polanya persis tebakan: berurutan ≈ 2500, bersamaan ≈ 1500.

## Kenapa dinaikkan ke 1500

Angka 800 dan 1000 selisihnya cuma 800 ms — di layar orang bisa saja mengira itu noise. Dengan 1500, jarak keduanya menjadi 1000 ms penuh: cukup lebar untuk dibuktikan dan dijelaskan, dan polanya tidak berubah.

## Kenapa bisa begitu

`delay()` menunda **coroutine**, bukan thread. Selama `ambilLaporan` menunggu 1000 ms, thread yang menjalankannya bebas mengerjakan `ambilRiwayat` yang sudah dimulai `async`. Dua `async` berangkat hampir bersamaan, jadi total = yang terlama (1500), bukan jumlah (2500).

Di mode berurutan tidak ada `async`, jadi `ambilRiwayat` baru dipanggil setelah `ambilLaporan` selesai. Tidak ada yang berjalan bersamaan, karena itu totalnya jumlah.
