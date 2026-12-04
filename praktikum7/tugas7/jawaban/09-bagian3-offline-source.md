# Bagian 3 Q1 - `SumberLaporanOffline`

`pantauSemua()` mengubah query SQLDelight menjadi `Flow<List<Laporan>>`:
`semua().asFlow().mapToList(Dispatchers.Default)`, lalu memetakan setiap
`LaporanEntity` menjadi model `Laporan`. UI mengamati database, bukan request
jaringan langsung.

`segarkan()` mengambil daftar server lebih dulu. Hanya setelah request berhasil,
transaksi menghapus isi lama lalu menyimpan seluruh hasil baru. Jika request
gagal, transaksi belum dimulai dan cache lama tetap aman. Transaksi mencegah
daftar setengah terhapus atau setengah tersimpan.
