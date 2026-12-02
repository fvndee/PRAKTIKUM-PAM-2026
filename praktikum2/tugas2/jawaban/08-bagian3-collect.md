# Bagian 3 · Pertanyaan 1 — `aliran.collect { }` dua kali berturut-turut

```kotlin
val aliran = pantauStatus(7)
aliran.collect { status -> println("  #1 ${status.label()}") }
aliran.collect { status -> println("  #2 ${status.label()}") }
```

## Keluaran

```
-- Q1: aliran.collect {} dua kali berturut-turut --
collect #1 mulai
  #1 Menunggu petugas
  #1 Ditangani Pak Joko
  #1 Selesai: Lampu proyektor diganti
collect #1 selesai
collect #2 mulai
  #2 Menunggu petugas
  #2 Ditangani Pak Joko
  #2 Selesai: Lampu proyektor diganti
collect #2 selesai
lama collect #1: 3522 ms
lama collect #2: 3522 ms
```

## Lama tiap putaran

3522 ms = 1500 + 2000 + jitter ~22 ms. Sama untuk kedua putaran.

## Kenapa Flow dijalankan ulang, bukan sekali saja

`pantauStatus()` menghasilkan **cold flow**. Blok `flow { }` baru dieksekusi ketika ada yang mulai mengumpulkan, dan eksekusinya selesai ketika `collect` berhenti. Hasil `val aliran = pantauStatus(7)` hanyalah resep, bukan data yang sudah jalan.

Akibatnya:

1. `collect` pertama membangunkan blok `flow`, memanggil `emit` dari `Baru`, menunggu 1500 ms, `emit` `Diproses`, menunggu 2000 ms, `emit` `Selesai`, lalu selesai.
2. `collect` kedua membangunkan blok yang **sama dari awal lagi**. Bukan melanjutkan, bukan mengulang sisa — mulai dari `emit(StatusLaporan.Baru)`.

Itu sebabnya tiap putaran 3522 ms penuh dan status `Menunggu petugas` muncul dua kali.

## Kalau tidak ingin diulang

Untuk status yang harus dibagi antar-pengumpul, gunakan flow panas: `StateFlow`/`SharedFlow` (atau `shareIn` pada flow dingin). Flow panas menyimpan/menyiarkan nilai sehingga `collect` kedua tidak memicu ulang sumbernya. Di Compose, `StateFlow` ini yang biasanya di-`collectAsState()`.

Praktisnya, `collect` dua kali pada cold flow berarti "ambil data dua kali". Untuk status laporan itu justru bisa dianggap benar (masing-masing layar ingin melihat riwayat lengkap dari awal), tetapi boros: 3,5 detik dan dua kali beban server untuk data yang sama.
