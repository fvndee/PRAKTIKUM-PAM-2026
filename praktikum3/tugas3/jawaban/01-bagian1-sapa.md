# Bagian 1 Q1 — Buat `SapaPelapor` di `commonMain/ui`, jalankan di desktop dan Android

`commonMain/kotlin/com/example/tugas3/ui/SapaPelapor.kt`

```kotlin
@Composable
fun SapaPelapor(nama: String, modifier: Modifier = Modifier) {
    Text(
        text = "Halo, $nama",
        modifier = modifier,
        fontSize = 24.sp,
    )
}
```

Empat aturan composable yang dipenuhi:

| Aturan | Dipenuhi lewat |
|---|---|
| Diberi anotasi `@Composable` | baris pertama fungsi |
| Dipanggil dari composable lain | `App()` memanggil `SapaPelapor(nama = "Rina")` |
| Tidak mengembalikan `View` | fungsi `Unit`, isinya `Text` yang memancarkan UI |
| Nama PascalCase | `SapaPelapor`, bukan `sapaPelapor` |

Dijalankan di dua target:

- **Desktop**: `com.example.tugas3.Main.kt` membuka `Window` lalu `LaporKampusApp()`.
- **Android**: `MainActivity` memanggil `LaporKampusApp()` lewat `setContent`.

Bukti: `bukti-desktop/android-bagian1.png` (render desktop) dan `bukti/android-bagian1.png` (emulator). Keduanya menampilkan "Halo, Rina" di atas tiga tombol.

Kenapa `modifier: Modifier = Modifier` jadi parameter terakhir: memberi pemanggil kendali tata letak tanpa harus tahu isi internal komponen. Ini kebiasaan Compose yang dipakai di semua composable berikutnya.
