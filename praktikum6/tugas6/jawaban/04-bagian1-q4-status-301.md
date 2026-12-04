# Bagian 1 Q4 - Cabang 3xx dan uji 301

`ArtikelStatus.kt` (commonMain):

```kotlin
fun artikelStatus(kode: Int): String = when {
    kode in 200..299 -> "Berhasil"
    kode in 300..399 -> "Dialihkan (pindah permanen)"
    kode in 400..499 -> "Permintaan salah"
    kode in 500..599 -> "Server bermasalah"
    else -> "Tidak dikenal"
}
```

Uji di emulator, `MainActivity` mencatat hasil `artikelStatus(301)` ke Logcat
sebelum layar dibuat. Bukti `bukti/bagian1-q4-logcat-301.txt`:

```text
I P6_Q4: 301 -> Dialihkan (pindah permanen)
```

`3xx` dipisah dari `2xx` dan `4xx` karena artinya berbeda: permintaan tidak gagal,
tetapi resource pindah alamat sehingga client harus mengikuti header `Location`
atau memberi tahu pengguna bahwa alamatnya berubah.
