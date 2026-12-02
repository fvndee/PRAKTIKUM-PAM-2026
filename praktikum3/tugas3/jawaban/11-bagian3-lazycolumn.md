# Bagian 3 Q3 — 200 laporan: `Column + forEach` vs `LazyColumn`

Data: `contohLaporan` berisi 200 `Laporan` (`data/Contoh.kt`). Pengukuran:
`./gradlew :run --args="--ukur"` (desktop, layar 411x891 dp, density 2).

## Hasil ukur di mesin ini

```
Column + forEach: 408 ms, 200 kartu disusun
LazyColumn     : 63 ms, 5 kartu disusun (sisanya menunggu digulir)
```

Sekitar **6,5x lebih cepat** dan **40x lebih sedikit kartu** yang disusun pada bingkai pertama. (Ukuran sebelumnya 365 vs 55 ms; angkanya bergeser sedikit antar-jalan, rasionya tetap.)

## Apa yang terjadi saat layar pertama kali dibuka

`Column + forEach` menyusun **semua** 200 kartu sebelum layar bisa tampil. Tiap kartu membuat `Card`, `Text`, `Box`, `LabelStatus`, dan mengukur teksnya. Biayanya naik linear: 200 laporan = 200 kali kerja, semua di bingkai pertama. Di layar ponsel ini terasa sebagai jeda satu-dua detik sebelum daftar muncul, dan memori menyimpan 200 subtree yang sebagian besar tidak terlihat.

`LazyColumn` hanya menyusun anak yang **sedang terlihat** (diukur: 5 dari 200) plus beberapa di luar tepi sebagai buffer. Sisanya tinggal sebagai `key` dan lambda, belum dibangun. Saat pengguna menggulir, kartu yang keluar dilepas dan yang masuk dibangun. Biaya awal konstan terhadap tinggi layar, bukan terhadap jumlah data.

## `key` membuat pengguliran tidak mengulang kerja

```kotlin
items(semua, key = { it.id }) { laporan -> ... }
```

Tanpa `key`, Compose mengenali anak berdasarkan **posisi**. Begitu daftar diurutkan ulang atau disisipi laporan baru, semua posisi bergeser dan seluruh kartu dianggap baru — animasi dan state (mis. posisi gulir di dalam kartu) hilang. Dengan `key = { it.id }`, Compose tahu kartu nomor 199 tetap kartu yang sama meski posisinya berubah, jadi ia memindahkan dan memakai ulang subtree-nya.

## Kapan `Column + forEach` masih pantas

- Daftar pendek yang pasti muat di layar: 3–7 item, mis. ringkasan status, daftar tombol, isi kartu detail. Di sini `LazyColumn` justru menambah kerumitan tanpa manfaat.
- Isi yang tidak bisa digulir: header, footer, baris tetap.
- Saat butuh mengukur semua anak sekaligus (mis. `IntrinsicSize`), karena `LazyColumn` tidak mendukung pengukuran intrinsik.

Aturan praktis: **kalau jumlahnya bisa bertambah dari data pengguna atau server, pakai `LazyColumn`. Kalau jumlahnya tetap dan kecil, `Column` cukup.** Batas praktisnya sekitar 10–15 item; di atas itu `Column` mulai terasa.

## Kenapa di proyek ini dipakai `LazyColumn`

`LayarDaftar` menampilkan 10 laporan sekarang, tapi berasal dari 200 dan akan tumbuh dari server di minggu 6. Memakai `Column` sekarang berarti harus mengganti ke `LazyColumn` nanti — kerja dua kali untuk hasil yang sama. `LazyColumn` sekarang juga sudah menyiapkan `key`, yang akan berguna begitu laporan baru disisipkan di atas.
