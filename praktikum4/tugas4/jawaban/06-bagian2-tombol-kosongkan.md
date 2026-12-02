# Bagian 2 - Q2: tombol Kosongkan di `FormLaporan`

```kotlin
Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
    OutlinedButton(onClick = {
        judul = ""
        lokasi = ""
    }) { Text("Kosongkan") }

    Button(
        onClick = {},
        enabled = judul.isNotBlank() && lokasi.isNotBlank(),
    ) { Text("Kirim") }
}
```

## Hasil di emulator

- Sebelum: `Judul = ACLabGKU`, `Lokasi` kosong, tombol **Kirim disabled** karena
  `enabled` bergantung pada state yang sama.
- Sesudah menekan **Kosongkan**: kedua kolom kembali kosong dan tombol Kirim tetap
  disabled (bukti `bukti/bagian2-q2-sebelum-kosongkan.png` dan
  `bukti/bagian2-q2-setelah-kosongkan.png`).

Yang penting di sini: tombol tidak menyimpan state apa pun. Ia hanya *event* yang naik
ke pemilik state (`FormLaporan`), dan pemilik state yang mengubah nilai. Karena tombol
dan kolom membaca variabel yang sama, hasil kosongnya langsung terlihat di semua tempat;
tidak ada dua salinan state yang bisa berbeda.
