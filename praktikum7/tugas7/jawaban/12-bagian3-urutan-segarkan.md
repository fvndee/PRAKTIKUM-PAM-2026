# Bagian 3 Q4 - Urutan salah saat `segarkan()`

`segarkan()` mengambil data server lebih dulu, baru membuka transaksi untuk
menghapus cache lama dan menyimpan data baru. Jika urutan dibalik, cache lama
terhapus sebelum request selesai. Saat offline atau request gagal, layar tinggal
menampilkan daftar kosong.

Urutan yang benar mempertahankan cache terakhir bila request gagal. Penggantian
cache dilakukan dalam satu transaksi, jadi layar tidak menerima keadaan setengah
terhapus/setengah tersimpan. ViewModel juga hanya memanggil `segarkan()` otomatis
saat database kosong; cache terisi tidak ditimpa setiap aplikasi dibuka.
