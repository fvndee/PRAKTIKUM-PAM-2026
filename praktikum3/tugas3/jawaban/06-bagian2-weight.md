# Bagian 2 Q2 — `BarisLokasi`: `weight(2f)` lokasi, `weight(1f)` waktu

`commonMain/kotlin/com/example/tugas3/ui/components/BarisLokasi.kt`

```kotlin
Row(modifier = Modifier.fillMaxWidth()) {
    Text(lokasi, modifier = Modifier.weight(2f))
    Text(waktu, modifier = Modifier.weight(1f), color = Color.Gray)
}
```

## Hasil

```
GKU 1 R201                              08.40
```

## Kenapa begitu

`weight(f)` membagi **sisa ruang** yang belum dipakai anak lain, sesuai perbandingan angka. Di sini total bobot 2 + 1 = 3, jadi lokasi mendapat 2/3 lebar baris dan waktu 1/3.

- `weight(2f)` pada lokasi: lokasi biasanya lebih panjang ("GKU 1 R201", "Lab TI 2 lantai 3"), jadi butuh porsi lebih besar. Kalau terlalu panjang, ia yang dibungkus (wrap) lebih dulu, bukan waktu.
- `weight(1f)` pada waktu: waktu selalu pendek ("08.40"), jadi cukup sepertiga. Efek sampingnya, teks waktu terdorong ke ujung kanan karena ruang sepertiga itu diisi dari kiri dan ia mulai setelah lokasi selesai.

Tanpa weight, seperti di `BarisLokasiTanpaWeight`:

```
GKU 1 R201  08.40
tanpa weight: sisa ruang kosong di kanan
```

Keduanya menempel kiri dan seluruh sisa lebar menganggur di kanan. Untuk baris yang harus "lokasi kiri, waktu kanan", weight-lah yang membuat keduanya berbagi lebar. Alternatif tanpa weight adalah `Arrangement.SpaceBetween` pada Row — sah, tetapi hasilnya waktu menempel paling kanan tanpa jaminan porsi; kalau lokasi panjang, waktu bisa terpotong.

Bukti: `bukti/android-bagian2.png` dan `bukti-desktop/android-bagian2.png` — dua baris, dengan dan tanpa weight, terlihat langsung bedanya.
