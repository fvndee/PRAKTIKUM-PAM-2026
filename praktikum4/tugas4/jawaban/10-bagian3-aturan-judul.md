# Bagian 3 - Q2: aturan judul minimal 3 huruf di `bisaKirim` dan pesan galat

## Perubahan kode

Aturan judul dipindah ke `FormLaporanUiState` (`model/Laporan.kt`):

```kotlin
val bisaKirim: Boolean
    get() = judul.trim().length >= 3 && lokasi.isNotBlank() && deskripsi.isNotBlank()

/** Pesan galat judul; null bila judul kosong (belum diisi) atau sudah valid. */
val galatJudul: String?
    get() = if (judul.isNotBlank() && judul.trim().length < 3) "Judul minimal 3 huruf" else null
```

Layar hanya menampilkan `galatJudul` (`ui/screens/FormLaporanScreen.kt`):

```kotlin
KolomTeks("Judul", state.judul, onValueChange = vm::ubahJudul)
state.galatJudul?.let {
    Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(start = 16.dp))
}
```

Kenapa galat tidak kosong saat judul masih kosong: kolom yang belum disentuh tidak
langsung menampilkan galat. Galat hanya muncul setelah pengguna mengetik sesuatu.

## Hasil di emulator

- Judul `AB` (2 huruf): galat merah `Judul minimal 3 huruf` muncul. Tombol Kirim tetap nonaktif.
  Bukti: `bukti/bagian3-q2-galat-judul.png`
- Judul `ABC` (3 huruf): galat hilang. Tombol Kirim tetap nonaktif karena Lokasi dan Deskripsi masih kosong, sesuai aturan `bisaKirim`.
  Bukti: `bukti/bagian3-q2-judul-valid.png`

## Ringkasan

Aturan validasi hidup di satu tempat, yaitu model. ViewModel dan layar tidak menyalin aturannya sendiri. Jadi tombol dan pesan galat tidak mungkin berbeda pendapat.
