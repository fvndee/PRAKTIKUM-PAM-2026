# Tugas 6 - Networking REST API dengan Ktor

## API yang dipakai

```text
https://jsonplaceholder.typicode.com
GET    /posts          -> semua laporan
GET    /posts/{id}     -> satu laporan
POST   /posts          -> kirim laporan baru
PUT    /posts/{id}     -> ganti laporan
DELETE /posts/{id}     -> hapus laporan
```

Data JSON dipetakan `LaporanDto` -> `Laporan` lewat `keLaporan()`. Klien dibuat
sekali (`createHttpClient()`), engine OkHttp di Android dan CIO di Desktop.

## Tiga keadaan layar daftar

| Keadaan | Tampilan |
| --- | --- |
| `Memuat` | spinner |
| `Berhasil` | daftar laporan |
| `Gagal` | pesan `pesanUntuk(e)` + tombol `Coba lagi` |

| Keadaan | Tangkapan layar |
| --- | --- |
| Memuat | `bukti/bagian3-memuat.png` |
| Berhasil | `bukti/bagian3-berhasil.png` |
| Gagal (mode pesawat) | `bukti/bagian3-gagal.png` |
| Setelah `Coba lagi` | `bukti/bagian3-coba-lagi-berhasil.png` |

## Form

`FormLaporanViewModel` mengirim lewat `Sumber.kirim()` (POST). Form baru kembali
setelah server menjawab dan pesan `Laporan terkirim` muncul. Bukti:
`bukti/bagian3-q3-logcat-kirim.txt` (`id=101 judul=Lampu koridor padam`).

## Struktur singkat

```text
data/ApiLaporan.kt            endpoint GET/POST/PUT/DELETE
data/HttpClientFactory.kt     satu HttpClient + ContentNegotiation
data/Sumber.kt                kontrak data
data/SumberLaporanJaringan.kt implementasi jaringan
viewmodel/LaporanViewModel.kt Memuat/Berhasil/Gagal/Kosong
viewmodel/FormLaporanViewModel.kt kirim lewat Sumber
```

Jawaban tiap soal ada di `jawaban/`.

## Menjalankan

```powershell
$env:JAVA_HOME="C:\Program Files\Android\Android Studio\jbr"
.\gradlew.bat :assembleDebug
adb install -r build\outputs\apk\debug\tugas6-debug.apk
adb shell am start -n com.example.tugas6/.MainActivity
```
