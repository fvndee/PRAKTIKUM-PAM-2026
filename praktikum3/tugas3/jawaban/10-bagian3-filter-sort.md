# Bagian 3 Q2 — Hanya laporan belum `Selesai`, terbaru di atas, dengan `filter` dan `sortedByDescending`

`commonMain/kotlin/com/example/tugas3/data/Contoh.kt`

```kotlin
fun laporanAktifTerbaru(semua: List<Laporan>): List<Laporan> =
    semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }
```

Dipakai di `LayarDaftar`:

```kotlin
LayarDaftar(
    semua = laporanAktifTerbaru(contohLaporan).take(10),
    onPilih = {},
)
```

## Hasil

200 data contoh masuk, keluar 10 kartu. Judul teratas `#199`, lalu `#198`, `#197` … — id menurun, jadi yang paling baru di atas. Laporan berstatus `Selesai` tidak muncul sama sekali.

## Kenapa `id` dianggap "terbaru"

Model `Laporan` belum punya kolom waktu. Di data contoh, `id` naik seiring urutan masuk, jadi `id` terbesar = laporan terakhir dibuat. Ini pilihan sadar, bukan kelalaian: menambah `LocalDateTime` sekarang berarti membawa `kotlinx-datetime` dan mengubah model yang sudah dipakai minggu 3 — dan urutannya belum dibutuhkan untuk hal lain. Saat server sungguhan datang (minggu 6), ganti ke `sortedByDescending { it.dibuatPada }`.

## Kenapa `filter` sebelum `sortedByDescending`

`filter` memangkas jumlah elemen dulu; pengurutan kemudian bekerja pada sisa yang lebih kecil. Kalau dibalik, pengurutan mengolah 200 elemen untuk membuang sebagian besar hasilnya. Ini prinsip yang sama dengan urutan `filter` sebelum `map` di praktikum 2.

## `!is StatusLaporan.Selesai` vs `is StatusLaporan.Baru`

Memakai `!is Selesai` berarti `Ditolak` tetap tampil. Itu memang yang diinginkan: laporan yang ditolak masih perlu dilihat pelapor untuk tahu alasannya. Kalau memakai `is Baru`, laporan yang sedang `Diproses` dan `Ditolak` akan hilang dari layar — pengguna tidak bisa memantau apa yang sudah ditangani.

## `sortedByDescending`, bukan `reversed`

`sortedByDescending` menerima selector (`{ it.id }`), jadi tidak bergantung pada urutan sumber. Kalau sumber datang tidak terurut dari server, `filter { }.reversed()` akan menghasilkan urutan yang salah. `sortedByDescending` selalu benar apa pun urutan masuknya.
