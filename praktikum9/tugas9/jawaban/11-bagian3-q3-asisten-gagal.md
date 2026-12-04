# Bagian 3 Q3 - `AsistenGagal` dan layar tanpa crash

```kotlin
class AsistenGagal : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        delay(800)
        return Result.failure(IllegalStateException("AI gagal (uji)"))
    }
}
```

Untuk menguji tanpa mengubah kode, `MainActivity` menerima extra debug:

```bash
adb shell am start -n com.example.tugas9/.MainActivity --ez gagal true
```

## Hasil

`bukti/bagian3-q3-gagal.png`:

- pesan singkat: **"Saran AI belum bisa dibuat. Coba lagi."** (merah)
- tombol `Coba lagi`
- kolom deskripsi tetap berisi `kran bocor` dan masih bisa diketik
- aplikasi **tidak menutup** dan tidak menampilkan stack trace ke pengguna

## Kenapa aman

- `AsistenGemini` membungkus semua langkah dalam `runCatching`, jadi exception
  jaringan/HTTP/JSON menjadi `Result.failure`, bukan crash.
- `AsistenViewModel` memetakan kegagalan menjadi `AsistenUiState.Gagal` dengan
  pesan pendek; detail teknis tidak ditampilkan ke pengguna.
- Layar hanya merender keadaan; tidak ada `!!` atau asumsi "pasti berhasil".
- `CancellationException` dilempar ulang supaya pembatalan coroutine bukan
  dianggap error.

Yang perlu ditambahkan di produksi: mencatat detail error ke log/konsol
pengembang (tanpa data pribadi) supaya masalah 429 atau kunci salah bisa
didiagnosis.
