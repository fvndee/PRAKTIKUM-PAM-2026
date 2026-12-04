# Bagian 3 Q3 - Tabel `Draf` dan autosave form

Tabel `Draf` menyimpan `judul`, `lokasi`, `deskripsi` pada satu baris (id 1).
Saat `FormLaporanViewModel` dibuat, `ambilDraf()` mengisi ulang state; setiap
perubahan di-debounce 500 ms lalu ditulis ke `simpanDraf`. Setelah kirim sukses,
draf dihapus.

Bukti emulator `emulator-5554`:

| Langkah | Hasil | Bukti |
| --- | --- | --- |
| isi Judul/Lokasi/Deskripsi | nilainya masuk form | `bagian3-q3-draf-sebelum-tutup.png` |
| `am force-stop` lalu buka ulang | ketiga isian kembali | `bagian3-q3-draf-setelah-buka-ulang.png` (+ `.xml`) |
| tap `Kirim` | form kosong, pesan `Laporan terkirim`, laporan masuk daftar | `bagian3-q3-setelah-kirim.png` (+ `.xml`) |

Setelah kirim, baris `#101 Draf uji P7` muncul di daftar, membuktikan laporan
benar-benar ditulis ke database, bukan hanya di memori.

## Kesalahan yang ditemukan saat uji

Versi pertama memakai `System.currentTimeMillis()` sebagai id. Nilai itu
meluap saat dipersempit ke `Int`, sehingga baris baru dapat menimpa baris lain
dan tidak muncul di daftar. Perbaikannya: id baru = `max(id) + 1`.
