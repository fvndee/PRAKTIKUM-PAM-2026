# Bagian 1 Q3 - `isNotBlank` diganti `isEmpty`

Perubahan sementara di `FormLaporanUiState`:

```kotlin
// semula
get() = judul.isNotBlank() && lokasi.isNotBlank() && !sedangMengirim
// diubah
get() = judul.isEmpty() && lokasi.isEmpty() && !sedangMengirim
```

Tebakan sebelum dijalankan: `formKosongTidakBisaDikirim` gagal (form kosong
justru dianggap bisa dikirim), dan `judulDanLokasiTerisiBisaDikirim` gagal juga
(judul terisi dianggap tidak bisa). `judulHanyaSpasi…` tetap lulus karena `" "`
tidak kosong, jadi `isEmpty()` bernilai false seperti harapan test.

Hasil `./gradlew :desktopTest` (`bukti/bagian1-q3-merah.txt`):

```text
FormLaporanUiStateTest[desktop] > formKosongTidakBisaDikirim[desktop] FAILED
    java.lang.AssertionError at FormLaporanUiStateTest.kt:13
FormLaporanUiStateTest[desktop] > judulDanLokasiTerisiBisaDikirim[desktop] FAILED
    java.lang.AssertionError at FormLaporanUiStateTest.kt:25
4 tests completed, 2 failed
```

Tepat dua test merah, sesuai tebakan. Setelah `isNotBlank()` dikembalikan,
`:desktopTest` hijau lagi (4 lulus). Inilah gunanya test: satu kata yang diubah
langsung menunjuk aturan yang rusak, tanpa perlu menjalankan aplikasi.
