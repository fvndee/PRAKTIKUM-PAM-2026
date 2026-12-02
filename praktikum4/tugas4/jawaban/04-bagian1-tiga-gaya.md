# Bagian 1 - Q4: state yang sama ditulis tiga gaya

Ketiganya menulis state `String` yang sama, hanya beda cara akses.

```kotlin
var gaya1 by remember { mutableStateOf("") }       // gaya 1: delegasi property
val gaya2 = remember { mutableStateOf("") }        // gaya 2: objek state eksplisit
val (gaya3, setGaya3) = remember { mutableStateOf("") } // gaya 3: destructuring
```

| Gaya | Cara membaca | Cara mengubah | Catatan |
|---|---|---|---|
| `var x by remember { mutableStateOf("") }` | `x` | `x = "AC"` | paling ringkas, dipakai di slide |
| `val x = remember { mutableStateOf("") }` | `x.value` | `x.value = "AC"` | sering muncul di dokumentasi lama |
| `val (x, setX) = remember { mutableStateOf("") }` | `x` | `setX("AC")` | mirip `useState` React |

## Bukti

Ketik `AC` di ketiga kolom: tiap kolom menyimpan teksnya sendiri dan baris
`panjang: 2 / 2 / 2` ikut terupdate. Ketiganya adalah `MutableState` yang di-`remember`,
jadi perilakunya identik: recomposition terjadi di composable yang membaca nilai itu.

- `panjang: 0 / 0 / 0` sebelum mengetik: `bukti/bagian1-q4-tiga-gaya.png`
- ketiganya ikut berubah setelah mengetik: `bukti/bagian1-q4-tiga-gaya-diisi.png`

Makna teknisnya sama karena `by`, `.value`, dan destructuring semuanya hanyalah
jalan pintas ke `MutableState.value`/`setValue`; tidak ada perbedaan performa.
Karena itu slide menyarankan memilih satu gaya dan konsisten di seluruh proyek.
