# Bagian 2 · Pertanyaan 2 — `async { }.await()` satu baris, kenapa kembali 1800 ms

## Kode yang diuji

```kotlin
val laporan = async { ambilLaporan(7) }.await()
val riwayat = async { ambilRiwayat(7) }.await()
```

## Hasil: **2522/2518 ms** di mesin ini, bukan 1000, bukan 1500

```
-- async { }.await() satu baris (salah) --
laporan : #7 Proyektor mati, GKU 1 R201 / riwayat: 2 entri
total   : 2518 ms
```

Jadi bukan 1800 (soal menyebut 1800 karena modulnya masih pakai `delay(800)`; lihat catatan di bawah).

## Kenapa kembali 1800/2500 dan bukan 1000/1500

`await()` adalah **titik tunggu**. Pada baris pertama, coroutine induk berhenti di `await()` sampai `ambilLaporan` selesai (±1000 ms). Setelah itu baris kedua baru dijalankan, dan `async` keduanya baru dibuat pada saat itu. Artinya:

- `ambilRiwayat` tidak pernah berjalan bersamaan dengan `ambilLaporan`.
- Kedua `async` tetap berurutan, jadi total = 1000 + 1500 = 2500 ms.

`async` hanya membuat coroutine anak; ia tidak menunggu. `await()` yang menunggu. Kalau `await()` dipasang langsung di belakang `async` pertama, seluruh manfaat `async` hilang — hasilnya identik dengan memanggil fungsi `suspend` biasa tanpa `async`. Yang membuat `async` berguna adalah membuat **dua-duanya dulu**, baru menunggu belakangan:

```kotlin
val laporan = async { ambilLaporan(7) }
val riwayat = async { ambilRiwayat(7) }
laporan.await()
riwayat.await()
```

Itu yang menghasilkan 1510 ms.

## Catatan angka 1800

1800 ms adalah 1000 + 800: angka modul, dari versi sebelum `ambilRiwayat` dinaikkan ke 1500. Logika yang menjelaskannya sama persis; hanya angka keduanya yang berganti. Kalau `ambilRiwayat` dikembalikan ke `delay(800)`, pola `async{}.await()` akan menghasilkan ~1800 ms.

## Aturan praktis

`async` yang langsung di-`await()` di baris yang sama itu sia-sia. Tulis `suspend` biasa kalau memang mau berurutan; pakai `async` kalau ada minimal dua pekerjaan yang mau dijalankan bersamaan dan hasilnya ditunggu di akhir.
