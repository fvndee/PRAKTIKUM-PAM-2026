# Bagian 3 Q3 - Form memanggil `sumber.kirim`

`FormLaporanViewModel(sumber: Sumber<Laporan>)` sekarang mengirim lewat sumber
jaringan, bukan `PenyimpananLaporan` in-memory:

```kotlin
val tersimpan = sumber.kirim(Laporan(0, judul, lokasi, deskripsi))
println("P6_Q3 terkirim: id=${tersimpan.id} judul=${tersimpan.judul}")
_uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
```

Form hanya kembali saat pesan itu muncul. `App` memakai `LaunchedEffect` atas
`formState.pesan`: begitu bernilai `"Laporan terkirim"`, form ditutup dan daftar
dimuat ulang (`vm.muat()`). Kalau request gagal, isi form dipertahankan dan pesan
error dari `pesanUntuk(e)` ditampilkan; pengguna tinggal menekan `Kirim` lagi.

Bukti emulator `emulator-5554`:

| Langkah | Hasil | Bukti |
| --- | --- | --- |
| isi form | tiga kolom terisi | `bukti/bagian3-q3-form-terisi.png` |
| tap `Kirim` | form tertutup, daftar dimuat ulang | `bukti/bagian3-q3-setelah-kirim.png` |
| log server | `POST` diterima, server memberi id 101 | `bukti/bagian3-q3-logcat-kirim.txt` |

Isi log:

```text
I System.out: P6_Q3 terkirim: id=101 judul=Lampu koridor padam
```

`id=101` berasal dari respons `201 Created` jsonplaceholder, jadi layar baru
kembali setelah server benar-benar menerima data. API latihan tidak menyimpan
POST permanen, jadi laporan itu tidak muncul lagi pada `GET` berikutnya.
