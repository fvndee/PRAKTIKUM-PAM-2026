# Bagian 3 Q2 - Mode pesawat dan data cache

Setelah sekali refresh berhasil, laporan tersimpan di tabel `LaporanEntity`.
Dengan mode pesawat aktif, layar tetap membaca database lewat aliran SQLDelight,
jadi daftar terakhir tetap tampil.

Bukti emulator `emulator-5554`:

| Langkah | Hasil | Bukti |
| --- | --- | --- |
| mode pesawat, app dibuka ulang | daftar terakhir tetap tampil | `bukti/bagian3-q2-offline-daftar-tetap.png` |
| mode pesawat, tap `Muat ulang` | pesan gagal muncul, daftar tidak hilang | `bukti/bagian3-q2-offline-dengan-pesan.png` |

Pesan yang tampil: `Tidak bisa terhubung. Periksa internet. Menampilkan data
terakhir yang tersimpan.`

`segarkan()` memanggil API lebih dulu. Transaksi hapus+simpan baru dimulai
setelah request berhasil, jadi kegagalan tidak pernah mengosongkan cache.
