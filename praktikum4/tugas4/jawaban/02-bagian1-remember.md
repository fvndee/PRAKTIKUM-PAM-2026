# Bagian 1 - Q2: perbaiki dengan `remember` + `mutableStateOf`, lalu hapus `remember`

## Perbaikan

```kotlin
var judul by remember { mutableStateOf("") }

OutlinedTextField(
    value = judul,
    onValueChange = { judul = it.take(40) },
)
Text("${judul.length} dari 40 karakter")
```

Hasil di emulator: `AC` yang diketik tetap terlihat di kotak teks dan penghitung berubah
jadi **"2 dari 40 karakter"** (bukti: `bukti/bagian1-q2-dengan-remember.png`).

## Yang terjadi

- `mutableStateOf` membungkus nilai menjadi objek `MutableState` yang diawasi Compose.
  Setiap penulisan `judul = ...` menandai pembaca state itu kotor, lalu Compose menjadwalkan
  recomposition pada composable yang membacanya.
- `remember` menyimpan objek state tersebut di dalam slot tabel composable. Tanpa `remember`,
  setiap pemanggilan ulang composable membuat `mutableStateOf("")` baru, jadi nilai kosong lagi.

## Saat `remember` dihapus

Kode menjadi `val judul = mutableStateOf("")` tanpa `remember`. State masih memicu
recomposition, tapi isinya selalu baru:

- mengetik `A` -> kotak langsung kosong lagi, penghitung **"0 dari 40 karakter"**
  (bukti: `bukti/bagian1-q2-tanpa-remember.png`);
- tidak ada error kompilasi, jadi tidak mudah terlihat sebagai kesalahan. Ini yang membuat
  `remember` wajib: `mutableStateOf` mengurus "kapan gambar ulang", `remember` mengurus "nilai mana
  yang dipertahankan antar-pemanggilan".

Aturan praktis: `mutableStateOf` di dalam composable hampir selalu harus dibungkus `remember`
(kecuali state sengaja dibuang bersama seluruh layar).
