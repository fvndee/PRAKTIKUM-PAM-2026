# Bagian 2 Q4 - Query `simpan` dan `executeAsList()`

`QueryDemoViewModel` memanggil `simpan` dua kali dengan ID demo 9007 dan 9008,
lalu `executeAsList()` melalui `SumberLaporanOffline.ujiSimpanDanBaca()`. Query
`semua` mengurutkan menurun, jadi hasil yang diharapkan: #9008 lalu #9007.
Tipe baris hasil adalah generated `LaporanEntity`: `id` menjadi `Long`, kolom
teks wajib `String`, dan `petugas` nullable `String?`.

Kode build lulus, tetapi output runtime belum dapat diverifikasi karena ADB tidak
menemukan emulator Android. Screenshot/output aktual belum direkam.
