# Bagian 1 Q3 - Tabel REST entitas utama

Entitas utama LaporKampus adalah `laporan`.

| Method | Endpoint | Arti |
| --- | --- | --- |
| `GET` | `/laporan` | ambil semua laporan |
| `GET` | `/laporan/{id}` | ambil satu laporan |
| `POST` | `/laporan` | kirim laporan baru; server yang menentukan id |
| `PUT` | `/laporan/{id}` | ganti seluruh isi laporan |
| `DELETE` | `/laporan/{id}` | hapus laporan |

Alamat menunjuk bendanya (`/laporan`, `/laporan/7`), method menunjuk aksinya.
`POST` ke `/laporan` (tanpa id) karena id belum ada; `PUT` dan `DELETE` selalu
menyertakan id karena bekerja pada baris yang sudah ada.
