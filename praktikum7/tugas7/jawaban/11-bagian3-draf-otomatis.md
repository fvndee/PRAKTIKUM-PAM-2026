# Bagian 3 Q3 - Tabel `Draf` dan autosave form

Tabel `Draf` menyimpan `judul`, `lokasi`, dan `deskripsi` di satu row dengan ID
konstan 1. Saat ViewModel dibuat, `ambilDraf()` mengisi ulang `FormLaporanUiState`.

ViewModel mengamati `_uiState` dan memakai `debounce(500)` sebelum menulis
nilai ke `simpanDraf`, supaya setiap ketikan tidak memicu write database.
Saat semua field kosong, draft dihapus. Setelah kirim sukses, draft juga dihapus;
jika kirim gagal, isi form dipertahankan dan pesan error muncul.

UI tetap stateless terhadap database: `FormLaporanScreen` menerima ViewModel,
menampilkan state, dan meneruskan event. ViewModel melakukan autosave dan
validasi, SQLDelight menjadi penyimpanan lokal.
