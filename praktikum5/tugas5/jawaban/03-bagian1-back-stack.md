# Bagian 1 - Q3: uji Daftar -> Detail 7 -> tombol Kembali -> Daftar

## Langkah

1. Jalankan aplikasi di emulator Android (bukan desktop, karena desktop tidak punya
   tombol Back sistem).
2. Beranda menampilkan `Daftar laporan (7)` dengan tujuh kartu hasil data contoh.
3. Ketuk kartu `#7 Pintu kelas macet`.
4. Tekan tombol Back sistem.

## Hasil

| Langkah | Bukti |
| --- | --- |
| Beranda, tujuh kartu | `bukti/bagian1-q3-beranda.png` |
| Detail `#7 Pintu kelas macet` | `bukti/bagian1-q3-detail-7.png` |
| Kembali ke Beranda | `bukti/bagian1-q3-kembali-beranda.png` |

Layar detail menampilkan `#7`, lokasi `Gedung B ruang 301`, status `Baru`, dan
deskripsi lengkap. Setelah Back ditekan, layar kembali ke daftar yang sama,
bukan keluar aplikasi. Ini artinya NavHost menangani Back sistem dengan
memanggil `popBackStack()`, bukan menutup Activity.

## Isi back stack

Sebelum menekan Back:

```
[RuteBeranda, RuteDetail(id=7)]
```

Setelah Back, entri `RuteDetail(7)` dibuang:

```
[RuteBeranda]
```

Karena `RuteBeranda` adalah `startDestination`, menekan Back sekali lagi akan
mengeluarkan aplikasi.

## Kenapa tombol Back bekerja tanpa kode tambahan

`NavHost` mendaftarkan `BackHandler` di Android. Saat ada entri di atas
start destination, Back memanggil `popBackStack()`. Kalau back stack hanya
tersisa start destination, Back diteruskan ke sistem dan Activity ditutup.
