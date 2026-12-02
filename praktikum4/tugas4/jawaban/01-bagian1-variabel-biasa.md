# Bagian 1 - Q1: `FormLaporan` versi variabel biasa + `println`

Dicoba di emulator Android (`tugas4`, 1080x2424): ketik `AC` di kolom judul.

## Hasil yang terlihat

- `println` memang jalan: log di layar bertambah jadi **3 baris** untuk dua huruf yang diketik
  (satu baris per event `onValueChange`, plus satu saat sel kosong).
- Kotak teks tetap **kosong** setelah kursor ditinggalkan.
- Teks penghitung tetap **"0 dari 40 karakter"**.

## Kenapa

```kotlin
var judul = ""            // variabel biasa, bukan state
OutlinedTextField(
    value = judul,
    onValueChange = {
        judul = it        // nilai berubah di memori
    },
)
Text("${judul.length} dari 40 karakter")
```

`var judul` hanya variabel lokal di dalam composable. Saat `onValueChange` menulis
`judul = "AC"`, nilai itu benar-benar berubah, dan `println` mencetaknya. Tapi Compose
tidak punya cara mengetahui nilai itu berubah, karena tidak ada `State`/`MutableState`
yang diawasi. Akibatnya:

1. tidak ada *recomposition*, jadi teks penghitung tidak pernah dihitung ulang;
2. setiap kali Compose menggambar ulang karena sebab lain, `var judul` diinisialisasi
   lagi dari `""`, sehingga isi kotak teks kembali kosong.

Kesimpulan: perubahan data yang tidak dibungkus state tidak akan sampai ke layar.
`println` adalah bukti bahwa lambda-nya dieksekusi, bukan bukti bahwa UI ikut berubah.

Bukti: `bukti/bagian1-q1-variabel-biasa.png`
