# Bagian 2 Q4 - `simpan` dua kali, lalu `executeAsList()`

Uji Android memanggil:

```kotlin
q.hapusSemua()
q.simpan(7, "AC mati", "GKU 1 R201", "Ruang panas", "Baru", null)
q.simpan(8, "Kursi patah", "GKU 2 R305", "Kaki longgar", "Baru", null)
q.semua().executeAsList()
```

Query `semua` mengurutkan `id DESC`, jadi hasil mengandung #8 lebih dulu,
lalu #7. Setiap baris bertipe generated `LaporanEntity`; kolom `id` menjadi
`Long`, teks wajib menjadi `String`, dan `petugas` nullable menjadi `String?`.

Output aktual dicatat di `bukti/bagian2-q4-query-output.txt`.
