# Bagian 3 - Q4: sambungkan form ke layar daftar lewat `PenyimpananLaporan`

## Alur data

```
FormLaporanScreen --(vm::kirim)--> FormLaporanViewModel.kirim()
                                        |
                                        v
                          PenyimpananLaporan.tambah(Laporan)
                                        |
                                        v  (StateFlow<List<Laporan>>)
LaporKampusApp --collectAsState--> DaftarLaporan(daftar)
```

`PenyimpananLaporan` adalah sumber data in-memory. Ia menyimpan `MutableStateFlow`
dan hanya membuka `StateFlow` ke luar.

```kotlin
object PenyimpananLaporan {
    private val _laporan = MutableStateFlow<List<Laporan>>(emptyList())
    val laporan: StateFlow<List<Laporan>> = _laporan.asStateFlow()

    fun tambah(laporan: Laporan) { _laporan.update { it + laporan } }
}
```

Layar daftar membaca sumber yang sama:

```kotlin
val daftar by PenyimpananLaporan.laporan.collectAsState()
DaftarLaporan(daftar)
```

`Tugas4App` cabang 3 sekarang memanggil `LaporKampusApp()`, bukan `FormLaporanScreen()` saja.

## Hasil di emulator

Bukti: `bukti/bagian3-q4-daftar-laporan.png`

- Form diisi `ABC`, `Lab`, `tidak`, lalu tombol Kirim ditekan.
- Pesan `Laporan terkirim` muncul, form kosong lagi, dan tombol Kirim nonaktif.
- Daftar laporan berubah menjadi `Daftar laporan (1)` dengan item `#1 ABC`, `Lab - tidak`.

## Ringkasan

- View tidak menyimpan data sendiri. Ia hanya menampilkan `StateFlow`.
- ViewModel memanggil `PenyimpananLaporan.tambah`. Layar tidak tahu data disimpan di mana.
- Nanti `PenyimpananLaporan` bisa diganti Ktor atau database tanpa mengubah ViewModel dan layar, selama bentuk `StateFlow` tetap sama.
