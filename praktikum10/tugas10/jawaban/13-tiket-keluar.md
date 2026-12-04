# Tiket keluar P10

## 1. Kenapa `assertEquals(1, terkirim.size)` gagal saat `advanceUntilIdle()` dihapus

`viewModelScope.launch` tidak berjalan seketika. Dengan
`StandardTestDispatcher`, coroutine baru masuk antrean dan baru dijalankan saat
disuruh. Tanpa `advanceUntilIdle()`, assert dieksekusi lebih dulu sehingga
`terkirim.size` masih `0` — pesan aslinya `expected:<1> but was:<0>`.

## 2. Kenapa muncul `KoinAppAlreadyStartedException`

`startKoin` memakai konteks global. Bila test pertama tidak memanggil
`stopKoin()`, konteks itu masih hidup saat test kedua memanggil `startKoin`
lagi. Solusinya `stopKoin()` di `@AfterTest`, sehingga setiap test mulai dari
konteks bersih.

## 3. Kenapa fake lebih baik daripada objek asli di test

- Cepat: tanpa jaringan, tanpa `delay` asli.
- Bisa diatur: `gagal = true` memaksa jalur error tanpa memutus internet.
- Bisa diperiksa: `terkirim` menunjukkan apa yang benar-benar dikirim.
- Tidak butuh Koin: layar bisa diuji dengan `FormLaporanViewModel(SumberUji())`.

Objek asli membuat hasil test bergantung pada jaringan, waktu, dan server —
persis hal yang membuat test "kadang lulus, kadang gagal".
