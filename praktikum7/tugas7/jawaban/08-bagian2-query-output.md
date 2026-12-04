# Bagian 2 Q4 - Query `simpan` dan `executeAsList()`

`QueryDemoViewModel` memanggil `simpan` dua kali (id demo 9007 dan 9008), lalu
membaca dengan `semua().executeAsList()`. Query `semua` memakai
`ORDER BY id DESC`, jadi urutan hasil: #9008 lalu #9007.

Bukti emulator `emulator-5554`:

- `bukti/bagian2-q4-hasil-query.png`: layar menampilkan `#9008 Uji kursi patah`
  di atas `#9007 Uji AC mati`.
- `bukti/bagian2-q4-hasil-query.xml`: dump UI dengan teks yang sama.
- `bukti/bagian2-q4-query-output.txt`: catatan Logcat `P7_Q4` berisi dua
  `LaporanEntity` (id, judul, lokasi, status, petugas).

Tipe baris hasil generated `LaporanEntity`: `id` menjadi `Long`, kolom `TEXT NOT
NULL` menjadi `String`, dan `petugas TEXT` menjadi `String?` (terlihat `null`
pada output).
