# Bagian 2 - Q1: `selesai` pada form dan `LaunchedEffect` setelah kirim

## Kode (`ui/screens/LayarForm.kt`)

```kotlin
@Composable
fun LayarForm(
    onSelesai: () -> Unit,
    onBatal: () -> Unit,
) {
    val vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() }
    val state by vm.uiState.collectAsState()

    LaunchedEffect(state.pesan) {
        if (state.pesan == "Laporan terkirim") onSelesai()
    }
    ...
}
```

`App.kt` menyerahkan aksi kembali:

```kotlin
composable<RuteForm> {
    LayarForm(onSelesai = { nav.popBackStack() }, onBatal = { nav.popBackStack() })
}
```

## Kenapa `LaunchedEffect`, bukan `if` biasa

`onSelesai()` mengubah back stack, dan mengubah state navigasi saat komposisi
sedang berjalan bisa memicu recomposition ganda. `LaunchedEffect` menunda
panggilan sampai komposisi selesai, dan hanya berjalan saat `state.pesan` berubah.

Kunci `state.pesan` dipakai supaya efek jalan sekali per pesan, bukan setiap
recomposition.

## Bukti di emulator

1. Beranda -> `Tambah laporan`.
2. Isi Judul `Pintu laboratorium`, Lokasi `Gedung C`, Deskripsi `kunci macet`.
   Bukti: `bukti/bagian2-q1-form-terisi.png`.
3. Tekan `Kirim`.

Hasil: aplikasi kembali sendiri ke Beranda, daftar menjadi `Daftar laporan (8)`,
dan kartu baru `#8 Pintu laboratorium` muncul di bawah.
Bukti: `bukti/bagian2-q1-setelah-kirim.png`.

Tidak ada kode navigasi di dalam form. Form hanya memanggil `onSelesai`;
pemanggil yang menentukan harus ke mana.
