# Bagian 3 Q4 - Keadaan keempat `Kosong`

Tantangan: tambah satu keadaan baru, lalu lihat apa yang dilakukan kompiler.

`viewmodel/DaftarUiState.kt`:

```kotlin
sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data object Kosong : DaftarUiState      // keadaan keempat
    data class Berhasil(val laporan: List<Laporan>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}
```

Saat keadaan ditambahkan dan `when` di `App.kt` belum diubah, build langsung
gagal. Bukti `bukti/bagian3-q4-error-when.txt`:

```text
e: .../App.kt:55:17 'when' expression must be exhaustive.
   Add the 'Kosong' branch or an 'else' branch.
   > Kotlin compiler: NO_ELSE_IN_WHEN
```

Setelah menambah cabang `DaftarUiState.Kosong -> Text("Belum ada laporan.")`,
build kembali sukses. `muat()` mengisi keadaan ini ketika server menjawab `200`
tetapi daftar kosong:

```kotlin
val hasil = sumber.semua()
if (hasil.isEmpty()) DaftarUiState.Kosong else DaftarUiState.Berhasil(hasil)
```

Itulah gunanya sealed interface: menambah keadaan memaksa semua `when`
diperbarui saat kompilasi, bukan gagal diam-diam saat aplikasi berjalan.
