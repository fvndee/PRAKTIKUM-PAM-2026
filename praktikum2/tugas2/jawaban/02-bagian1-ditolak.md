# Bagian 1 · Pertanyaan 2 — Tambah `Ditolak(alasan)`, catat error, lalu perbaiki

## Langkah 1: tambah subtipe tanpa menyentuh `label()`

```kotlin
data class Ditolak(val alasan: String) : StatusLaporan()
```

## Langkah 2: build gagal

```
e: file:///D:/.../model/LaporanExt.kt:3:37 'when' expression must be exhaustive.
   Add the 'is Ditolak' branch or an 'else' branch.
FAILURE: Build failed with an exception.
   > Kotlin compiler: NO_ELSE_IN_WHEN
```

Error lengkap:

```
e: file:///D:/Kuliah/Semester5/PRAKTIKUMPAM/praktikum2/tugas2/src/commonMain/kotlin/com/example/tugas2/model/LaporanExt.kt:3:37 'when' expression must be exhaustive. Add the 'is Ditolak' branch or an 'else' branch.
FAILURE: Build failed with an exception.
   > Kotlin compiler: NO_ELSE_IN_WHEN
BUILD FAILED in 2s
```

## Kenapa error ini muncul

`StatusLaporan` adalah `sealed class`: daftar subtipenya tertutup dan diketahui compiler saat kompilasi. Karena `label()` mengembalikan `String` (bukan `Unit`), Kotlin menuntut `when` menutup semua kemungkinan supaya hasilnya selalu ada. Begitu `Ditolak` ditambahkan, cabangnya belum ada, jadi `when` tidak lagi lengkap dan build berhenti. Tidak ada jalur yang bisa menghasilkan nilai `null` diam-diam.

Ini bukan gangguan, ini keuntungan utama sealed class: status baru tidak mungkin lolos tanpa label. Bandingkan dengan `status: String` — menambah `"Ditolak"` tidak akan memicu error apa pun; `label()` cuma akan jatuh ke `else` atau mengembalikan teks salah, dan bug itu baru terlihat di tangan pengguna.

## Langkah 3: perbaikan

```kotlin
is StatusLaporan.Ditolak -> "Ditolak: ${alasan}"
```

`else` sengaja tidak dipakai. Kalau `else` dipasang, status kelima di masa depan akan masuk diam-diam ke cabang itu dan salah label tanpa peringatan. Cabang eksplisit menjaga compiler tetap jadi jaring pengaman: setiap subtipe baru memaksa `label()` diperbarui.
