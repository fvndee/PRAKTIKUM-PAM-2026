# Bagian 3 Q2 - Mode pesawat dan data cache

Setelah satu kali refresh berhasil, laporan berada di tabel `LaporanEntity`.
Saat mode pesawat aktif, `pantauSemua()` tetap membaca tabel lokal melalui
SQLDelight `Flow`, jadi daftar terakhir tetap tampil setelah aplikasi dibuka
ulang. `segarkan()` gagal pada request jaringan dan mengubah `pesan`, tetapi
data lama tidak dihapus karena transaksi penggantian cache baru dimulai setelah
`api.semua()` berhasil.

Emulator Android tidak tersedia saat pengerjaan; verifikasi visual offline
masih perlu dilakukan pada perangkat/emulator setelah API sempat berhasil
menyegarkan cache.
