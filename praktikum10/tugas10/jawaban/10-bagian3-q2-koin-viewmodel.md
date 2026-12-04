# Bagian 3 Q2 - Layar memakai `koinViewModel()`

Isi layar tidak berubah; yang berubah hanya cara memperoleh ViewModel:

```kotlin
@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel = koinViewModel(),
    modifier: Modifier = Modifier,
) { /* sama seperti sebelumnya */ }

@Composable
fun AsistenScreen(
    vm: AsistenViewModel = koinViewModel(),
    modifier: Modifier = Modifier,
) { /* tampilkan Kosong / Saran / Gagal */ }
```

`App.kt` cukup memanggil `FormLaporanScreen()` dan `AsistenScreen()` tanpa
merakit apa pun. Parameter `vm` tetap ada, jadi UI test masih bisa menyuntikkan
ViewModel dengan `SumberUji` tanpa Koin:

```kotlin
setContent { FormLaporanScreen(vm = FormLaporanViewModel(SumberUji())) }
```

Bukti di `emulator-5554`:

| Bukti | Isi |
| --- | --- |
| `bukti/bagian3-q2-koin-viewmodel.png` | layar form + asisten, judul `ViewModel diperoleh dengan koinViewModel()`, tombol `Kirim` nonaktif saat form kosong |
| `bukti/bagian3-q2-asisten-saran.png` | setelah `Minta saran`, tampil `Saran: Pendingin - Saran untuk: AC di GKU 1 R201 net` |

Kedua ViewModel berasal dari `uiModule`; layar tidak tahu siapa membuatnya.
