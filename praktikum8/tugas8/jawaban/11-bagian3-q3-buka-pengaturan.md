# Bagian 3 Q3 - Tombol Buka Pengaturan

Saat izin sudah ditolak permanen, dialog sistem tidak muncul lagi. Karena itu,
ketika state `ditolak` bernilai true, layar menampilkan tombol yang membuka
halaman izin aplikasi:

```kotlin
Button(onClick = {
    val intent = Intent(
        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.parse("package:${context.packageName}"),
    ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(intent)
}) {
    Text("Buka Pengaturan")
}
```

`ACTION_APPLICATION_DETAILS_SETTINGS` membuka *App info* milik aplikasi sendiri,
bukan pengaturan sistem secara umum, jadi pengguna langsung berada di tempat
yang benar untuk mengubah izin `Kamera`.

Bukti (`emulator-5554`):

| Langkah | Bukti |
| --- | --- |
| izin ditolak, tombol muncul di bawah pesan error | `bukti/bagian3-q3-tombol-pengaturan.png` |
| tombol ditekan, halaman *App info -> Tugas 8* terbuka | `bukti/bagian3-q3-halaman-pengaturan.png` |

Dari halaman itu pengguna bisa memilih `Permissions -> Camera -> Allow`, lalu
kembali ke aplikasi. Aplikasi tidak memaksa atau mengulang dialog sendiri.
