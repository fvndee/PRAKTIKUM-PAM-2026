# Bagian 2 Q4 - Query `simpan` dan `executeAsList()`

`QueryDemoViewModel` memanggil `simpan` dua kali, lalu `executeAsList()` melalui
`SumberLaporanOffline.ujiSimpanDanBaca()`. Hasil ditampilkan di layar Android
sebagai `#8 Kursi patah ...` lalu `#7 AC mati ...`, sesuai `ORDER BY id DESC`.
Tipe baris hasil adalah generated `LaporanEntity`: `id` menjadi `Long`, kolom
teks wajib `String`, dan `petugas` nullable `String?`.

Uji query berjalan saat aplikasi dibuka. Output tersimpan pada area `Uji query
SQLDelight` di layar. Screenshot masih tertunda karena ADB tidak menemukan
emulator Android saat ini.
