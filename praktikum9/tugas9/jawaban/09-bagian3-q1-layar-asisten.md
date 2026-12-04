# Bagian 3 Q1 - Layar Asisten dengan `AsistenPalsu`

## Empat keadaan (`ui/AsistenUiState.kt`)

```kotlin
sealed interface AsistenUiState {
    data object Kosong : AsistenUiState
    data object Memuat : AsistenUiState
    data class Saran(val isi: SaranLaporan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}
```

| Keadaan | Yang tampil |
| --- | --- |
| `Kosong` | kolom deskripsi + tombol `Minta saran`, teks "Saran belum diminta." |
| `Memuat` | indikator + "Meminta saran...", kolom dan tombol nonaktif |
| `Saran` | kartu Saran AI: kategori/gedung/urgensi bisa diedit, tombol `Pakai`/`Abaikan` |
| `Gagal` | pesan singkat + tombol `Coba lagi`, form tetap bisa diisi |

## Mengapa `AsistenPalsu` dulu

`AsistenPalsu` mengembalikan `SaranLaporan("AC", "GKU 1", "Sedang", "data palsu")`
setelah `delay(1000)`. Dengan begitu layar bisa diselesaikan tanpa kunci API,
tanpa kuota, dan tanpa jaringan. `delay` sengaja ada supaya keadaan `Memuat`
benar-benar terlihat.

`AsistenViewModel` hanya bergantung pada `AsistenLaporan`, jadi mengganti palsu
ke Gemini nanti tidak menyentuh layar sama sekali.

## Bukti

| Keadaan | Bukti |
| --- | --- |
| `Kosong` | `bukti/bagian3-q1-kosong.png` |
| `Memuat` | `bukti/bagian3-q1-memuat.png` |
| `Saran` | `bukti/bagian3-q1-saran.png` |

Kartu saran menampilkan label `Saran AI`, dan nilai awalnya
`AC / GKU 1 / Sedang` dari data palsu. Setiap kolom tetap berupa kolom teks,
jadi pengguna bisa mengoreksi sebelum menekan `Pakai`.
