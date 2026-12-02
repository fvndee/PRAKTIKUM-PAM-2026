# Bagian 1 Q3 — `TombolAksi`: satu `Button`, satu `OutlinedButton`, satu `TextButton`

`commonMain/kotlin/com/example/tugas3/ui/components/TombolAksi.kt`

```kotlin
@Composable
fun TombolAksi(
    onKirim: () -> Unit,
    onSimpanDraf: () -> Unit,
    onBatal: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
        Button(onClick = onKirim, modifier = Modifier.fillMaxWidth()) { Text("Kirim laporan") }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = onSimpanDraf, modifier = Modifier.fillMaxWidth()) { Text("Simpan draf") }
        Spacer(Modifier.height(8.dp))
        TextButton(onClick = onBatal, modifier = Modifier.fillMaxWidth()) { Text("Batal") }
    }
}
```

## Kenapa tiga jenis, bukan tiga `Button`

Ketiganya mengekspresikan **tingkat kepentingan** yang berbeda, dan mata pengguna membaca perbedaan itu tanpa perlu diberi tahu:

| Komponen | Berat visual | Peran di layar ini |
|---|---|---|
| `Button` | penuh, berlatar | aksi utama — Kirim laporan |
| `OutlinedButton` | bergaris, tanpa latar | aksi kedua — Simpan draf |
| `TextButton` | teks saja | aksi ringan — Batal |

Kalau ketiganya `Button`, pengguna tidak tahu mana yang harus ditekan lebih dulu. Hierarki visual inilah gunanya, bukan dekorasi. `FloatingActionButton` dipakai terpisah di `LayarDaftar` karena perannya beda: satu aksi tunggal yang selalu tersedia di layar daftar.

## Kenapa callback, bukan state di dalam

`TombolAksi` tidak tahu apa yang terjadi saat tombol ditekan. Ia hanya memanggil `onKirim()`, `onSimpanDraf()`, `onBatal()`. Pemanggil yang memutuskan. Pola ini yang membuat komponen bisa dipakai ulang: layar daftar bisa mengirim laporan, layar detail bisa menyimpan draf, tanpa mengubah `TombolAksi` sama sekali.

Bukti: `bukti/android-bagian1.png` dan `bukti-desktop/android-bagian1.png`.
