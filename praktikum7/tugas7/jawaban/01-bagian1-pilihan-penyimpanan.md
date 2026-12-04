# Bagian 1 Q1 - Demo kehilangan data

Mode pesawat lalu menutup dan membuka ulang aplikasi menghapus data karena P6
menyimpan laporan di `MutableStateFlow` dan draft di memori ViewModel. Memori
proses hilang saat aplikasi dihentikan.

Pilihan penyimpanan lima data utama:

1. jumlah buka aplikasi dan tema gelap: **DataStore Preferences**;
2. laporan, status, dan draft form: **SQLDelight database**;
3. foto bukti: **berkas** dengan path disimpan di database.

Laporan perlu database karena berbentuk banyak baris yang dicari berdasarkan ID,
diurutkan, diubah sebagian, dan diamati sebagai `Flow`. DataStore cocok untuk
beberapa nilai kecil yang dibaca utuh; berkas cocok untuk data besar yang tidak
dicari sebagai tabel.
