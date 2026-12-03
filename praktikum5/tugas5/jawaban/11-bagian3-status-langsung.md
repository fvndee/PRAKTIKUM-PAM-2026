# Bagian 3 - Q3: status berubah langsung saat detail terbuka

## Kenapa ini sudah bekerja tanpa kode tambahan

Rantainya:

```
PenyimpananLaporan._laporan (MutableStateFlow)
    -> pantau(id)            (flow, delay 1,5 dtk lalu emitAll)
    -> map { Ada/TidakDitemukan }
    -> stateIn(WhileSubscribed)
    -> DetailViewModel.uiState (StateFlow)
    -> collectAsState()
    -> LayarDetail
```

`pantau(id)` tidak mengambil satu potret lalu berhenti; ia memakai `emitAll`
atas aliran daftar, jadi setiap `ubahStatus(id, ...)` yang meng-update
`_laporan` langsung diteruskan sampai ke layar. `LayarDetail` tidak perlu
dimuat ulang dan ViewModel tidak perlu diminta menyegarkan diri.

## Uji

Detail `#1 Lampu koridor mati` dibuka dan ditunggu sampai status `Baru` tampil.
Bukti: `bukti/bagian3-q3-sebelum-ubah-status.png`.

Lalu `PenyimpananLaporan.ubahStatus(1, "Diproses")` dipanggil dari sebuah
tombol uji sementara, tanpa meninggalkan layar detail dan tanpa menekan Back.
Status di layar langsung menjadi `Diproses`.
Bukti: `bukti/bagian3-q3-sesudah-ubah-status.png`.

Tombol `Uji ubah status` hanya alat uji: ia dipasang di `App.kt`, dipakai
memotret, lalu dihapus. Kode akhir tidak memuatnya, dan tidak ada tombol
tambahan di layar detail.

## Kenapa bukan `laporan.find { ... }` sekali ambil

Kalau layar detail dulu membaca `PenyimpananLaporan.laporan.value.find { ... }`
sekali saat komposisi, perubahan status di tempat lain tidak akan pernah
terlihat: yang dipegang hanya salinan lama. Mengumpulkan aliran (`collectAsState`
atas `StateFlow` turunan flow) adalah yang membuat tampilan selalu mengikuti
sumber data, bukan potret saat dibuka.
