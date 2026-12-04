# Bagian 3 Q4 - `File.kt` di Playground dan `tinggi` kosong

Kode di `jawaban/playground/FilePrioritas.kt`: server mengirim prioritas sebagai
`String`, lalu `keLaporan()` memanggil `prioritas.toInt()`. `muat()` menangkap
`NumberFormatException` dan melempar `IllegalStateException("Gagal memuat <id>")`.

## Sebelum dijalankan: tebakan

Data: `(1, "2")`, `(7, "tinggi")`, `(9, "1")`.

- Laporan 1 berhasil dicetak.
- Laporan 7 gagal di `toInt()`, dibungkus menjadi `IllegalStateException`.
- Exception itu tidak ditangkap di `main`, jadi program berhenti sebelum
  mencetak laporan 9.

Keluaran yang diharapkan:

```text
Siap: Laporan(id=1, prioritas=2)
Exception in thread "main" java.lang.IllegalStateException: Gagal memuat 7
Caused by: java.lang.NumberFormatException: For input string: "tinggi"
```

## Hasil

Logika yang sama dijalankan sebagai test (`PrioritasPlaygroundTest`), yang juga
merekam keluaran per langkah. Hasilnya:

```text
Siap: Model(id=1, prioritas=2)
Berhenti: Gagal memuat 7
```

Laporan 9 tidak pernah tercetak. Sesuai tebakan.

## Kalau `tinggi` diganti teks kosong

Sama: `"".toInt()` juga melempar `NumberFormatException`, jadi program tetap
berhenti di laporan 7 dengan pesan `Gagal memuat 7`. Test
`prioritasKosongJugaMenghentikanProgram` membuktikan hasilnya identik.

## Perbaikan

Yang salah bukan pesannya, tetapi **satu data buruk menghentikan seluruh
daftar**. Dua pilihan:

1. Toleran: `prioritas.toIntOrNull() ?: 0` (atau nilai default lain), sehingga
   laporan lain tetap tampil.
2. Tegas: validasi per baris dan tampilkan laporan bermasalah tanpa
   menghentikan proses.

Untuk aplikasi nyata, pilihan 2 lebih jujur: data rusak terlihat, tetapi daftar
lain tetap bisa dipakai.
