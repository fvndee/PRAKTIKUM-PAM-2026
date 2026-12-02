# Bagian 3 · Pertanyaan 2 — Tukar urutan `filter` dan `map`, perbaiki, jelaskan

## Error saat urutan salah (`map` dulu, lalu `filter`)

```kotlin
pantauStatus(7)
    .map { it.label() }              // Flow<String>
    .filter { it is StatusLaporan.Baru }  // filter memeriksa String
    .collect { println(it) }
```

Compiler menolak. Kalau `filter` memeriksa tipe seperti `it is StatusLaporan.Baru`, pesannya:

```
e: .../Main.kt:15:19 Check for instance is always 'false'.
   Kotlin compiler: IMPOSSIBLE_IS_CHECK_ERROR
```

Kalau `filter` memakai properti model seperti `it.status !is StatusLaporan.Baru`, pesannya:

```
e: .../Main.kt:15:22 Unresolved reference 'status' on receiver of type 'String'.
```

Dua-duanya berakar sama: setelah `map { it.label() }`, tipe elemen aliran berubah dari `StatusLaporan` menjadi `String`.

## Kenapa harus `filter` dulu, baru `map`

`map` mengubah tipe. `filter` memeriksa isi. Kalau `map` jalan lebih dulu:

- `map` mengubah `StatusLaporan` → `String` (`"Menunggu petugas"`, `"Ditangani Pak Joko"`, dst).
- `filter` kemudian menerima `String`. Ia tidak lagi bisa membedakan "Baru" dari "Diproses" lewat tipe data, hanya lewat teks — dan mencocokkan teks itu rapuh (tergantung label, bahasa, spasi).
- Upaya memeriksa tipe setelah `map` jadi mustahil, karena informasi tipe sudah hilang dan compiler tahu itu (karena itu error "selalu false").

Urutan benar mempertahankan tipe selama penyaringan:

```kotlin
pantauStatus(7)
    .filter { it !is StatusLaporan.Baru }   // masih StatusLaporan, aman diperiksa
    .map { it.label() }                     // baru ubah ke String setelah tersaring
    .onEach { println("  log: $it") }
    .collect { println("  notifikasi: $it") }
```

Dengan begitu `filter` bekerja pada model yang bisa diperiksa compiler, dan `map` hanya mengolah sisa yang memang mau ditampilkan. Ini juga lebih murah: label dibuat untuk dua status, bukan tiga.

## Keluaran

```
-- Q2: urutan BENAR (filter lalu map) --
  log: Ditangani Pak Joko
  notifikasi: Ditangani Pak Joko
  log: Selesai: Lampu proyektor diganti
  notifikasi: Selesai: Lampu proyektor diganti
```

`Menunggu petugas` (status `Baru`) tidak muncul — tersaring sebelum `map`, sesuai maksud "kita hanya peduli perubahan".

## Aturan umum

Operator yang **mengubah tipe** (`map`, `mapNotNull`, `transform`) diletakkan paling kanan, sedekat mungkin dengan `collect`. Operator yang **menyaring** (`filter`, `take`, `distinctUntilChanged`) diletakkan di kiri, saat tipe asli masih utuh. `onEach` untuk logging sebaiknya setelah `map` kalau yang ingin dicatat adalah teks yang tampil, sebelum `map` kalau yang ingin dicatat modelnya.
