# Bagian 3 Q2 - Tiga keadaan di layar daftar

`viewmodel/DaftarUiState.kt`:

```kotlin
sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Berhasil(val laporan: List<Laporan>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}
```

`LaporanViewModel.muat()` menjalankan `sumber.semua()` di `viewModelScope`:
state menjadi `Memuat`, lalu `Berhasil` atau `Gagal(pesanUntuk(e))`.
`CancellationException` dilempar ulang supaya pembatalan tidak dianggap error.

Layar memilih tampilan dengan `when`: spinner, daftar, atau pesan + tombol
`Coba lagi` yang memanggil `muat()`.

Bukti emulator `emulator-5554`:

| Keadaan | Cara memicu | Bukti |
| --- | --- | --- |
| `Memuat` | jaringan diperlambat (`emu network speed gsm`), app dibuka | `bukti/bagian3-memuat.png` |
| `Berhasil` | app dibuka dengan internet | `bukti/bagian3-berhasil.png` |
| `Gagal` | mode pesawat, app dibuka ulang | `bukti/bagian3-gagal.png` |
| Berhasil lagi | internet nyala, tap `Coba lagi` | `bukti/bagian3-coba-lagi-berhasil.png` |

Pesan gagal: `Tidak bisa terhubung. Periksa internet.`
