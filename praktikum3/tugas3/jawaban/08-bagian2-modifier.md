# Bagian 2 Q4 — Urutan Modifier: `padding(16).background(...).padding(8)` dan buktinya di emulator

`commonMain/kotlin/com/example/tugas3/ui/components/PerbandinganModifier.kt`

```kotlin
// A
Box(Modifier.padding(16.dp).background(kuning)) { Text("Diproses") }

// B
Box(Modifier.background(kuning).padding(16.dp)) { Text("Diproses") }
```

## Bukti

- `bukti/android-bagian2.png` (emulator 1080x2424, Android 16)
- `bukti-desktop/android-bagian2.png` (render desktop)

Di kedua gambar: **A** kotak kuning kecil seukuran teks, dengan ruang kosong 16 dp mengelilinginya. **B** kotak kuning besar, dengan teks berjarak 16 dp dari tepi kuning.

## Kenapa

Modifier dibaca **dari kiri ke kanan, seperti membungkus kado lapis demi lapis**. Modifier pertama adalah lapisan terluar.

- A: `padding` di luar dulu → ruang 16 dp ditambahkan di luar isi. `background` kemudian di dalam padding itu, jadi ia hanya mewarnai teks + padding-nya sendiri. Ruang 16 dp tetap transparan.
- B: `background` di luar dulu → latar seluas isi + padding yang ditambahkan sesudahnya. `padding` berikutnya mengecilkan isi, tetapi latar sudah ditetapkan lebih dulu, jadi kuning ikut melebar.

Urutan semantik yang sering dipakai:

```kotlin
Modifier
    .padding(16.dp)      // jarak dari tetangga
    .background(warna)   // latar kartu
    .padding(8.dp)       // napas di dalam kartu
    .clickable { }       // area ketuk selebar kartu
```

Kalau `clickable` ditaruh sebelum `padding`, area ketuk hanya seluas isi, bukan seluas kartu — pengguna harus tepat sasaran. Kalau `background` ditaruh sebelum `padding` luar, warna akan menabrak tetangga.

Bukti tambahan pada `HalamanLatihan(2)` menampilkan A dan B berdampingan dengan judul masing-masing, sehingga klaim ini bisa diperiksa langsung dari layar.
