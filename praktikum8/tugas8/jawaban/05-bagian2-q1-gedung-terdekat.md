# Bagian 2 Q1 - `gedungTerdekat` dan gedung keempat

Kode (commonMain, `domain/Gedung.kt`) memakai jarak kuadrat supaya tidak perlu
`sqrt`:

```kotlin
fun gedungTerdekat(posisi: Koordinat): String? = GEDUNG.minByOrNull { (_, g) ->
    (g.lat - posisi.lat) * (g.lat - posisi.lat) +
        (g.lon - posisi.lon) * (g.lon - posisi.lon)
}?.key
```

Gedung: `GKU 1`, `GKU 2`, `Lab TI`, dan gedung keempat **Perpustakaan**.

## Tebakan sebelum dijalankan

Posisi uji `(-6.9705, 107.6305)`.

| Gedung | selisih lat | selisih lon | jarak kuadrat |
| --- | --- | --- | --- |
| GKU 1 | 0,0005 | 0,0005 | 0,00000050 |
| Lab TI | 0,0025 | 0,0025 | 0,00001250 |
| GKU 2 | 0,0045 | 0,0055 | 0,00005050 |
| Perpustakaan | 0,0095 | 0,0095 | 0,00018050 |

Tebakan: **GKU 1**.

## Hasil

Dijalankan di aplikasi Android (`emulator-5554`), tombol `Gedung terdekat`
menampilkan `Status: Gedung terdekat: GKU 1`
(`bukti/bagian2-q1-gedung-terdekat.png`). Sesuai tebakan.

Menambah gedung keempat tidak mengubah pemenang di posisi ini, tetapi ikut
diperhitungkan: kalau posisi digeser ke `-6.9799, 107.6399`, hasilnya berubah
menjadi `Perpustakaan`.
