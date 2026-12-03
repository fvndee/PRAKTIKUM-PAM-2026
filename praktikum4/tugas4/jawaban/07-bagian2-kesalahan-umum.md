# Bagian 2 - Q3: ulangi kesalahan umum, tangkap hasilnya, lalu perbaiki

## Kesalahan yang diulang sengaja

```kotlin
// ui/bagian2/KolomTeksSalah.kt
@Composable
fun KolomTeksSalah(label: String) {
    var teks by remember { mutableStateOf("") }   // state di dalam komponen
    OutlinedTextField(value = teks, onValueChange = { teks = it }, ...)
}
```

Hasil di emulator (`bukti/bagian2-q3-sebelum-diperbaiki.png`): kolom Judul berisi
`AC`, kolom Lokasi berisi `Lab`, tetapi baris pratinjau tetap

```
Pratinjau: (parent tidak bisa membaca isi kolom di bawah)
```

## Kenapa salah

- `remember` membuat state itu milik komponen, bukan milik form. Setiap instance
  `KolomTeksSalah("Judul")` dan `KolomTeksSalah("Lokasi")` punya nilai sendiri.
- Parent tidak punya referensi ke `teks`, jadi tidak bisa membaca isinya,
  tidak bisa mengisinya, dan tidak bisa mengosongkannya.
- Akibat praktis: pratinjau, validasi, tombol kirim, dan "Kosongkan" tidak bisa
  bekerja karena semuanya butuh membaca isi form. Menambah fitur apa pun jadi
  mustahil tanpa membongkar komponen.

## Perbaikan

State ditarik ke form (state hoisting), lalu kolom kembali memakai `KolomTeks`
stateless dari Q1:

```kotlin
var judul by remember { mutableStateOf("") }
var lokasi by remember { mutableStateOf("") }
Text("Pratinjau: $judul / $lokasi")
KolomTeks("Judul", judul) { judul = it }
KolomTeks("Lokasi", lokasi) { lokasi = it }
```

Hasil di emulator (`bukti/bagian2-q3-setelah-diperbaiki.png`): pratinjau ikut berubah
setiap ketikan, di sini `Pratinjau: ACLabLab /`.

Kesimpulan: state harus tinggal di pemilik logika (form), bukan di komponen tampilan.
Komponen tampilan sebaiknya stateless supaya bisa dipakai ulang dan diuji.
