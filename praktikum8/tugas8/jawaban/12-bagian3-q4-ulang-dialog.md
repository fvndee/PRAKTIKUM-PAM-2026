# Bagian 3 Q4 - Menguji ulang dialog izin

Setelah dua kali ditolak, Android menandai izin dengan `USER_FIXED`, sehingga
dialog tidak muncul lagi. Untuk mengembalikan keadaan awal ada dua cara:

```bash
adb shell pm clear com.example.tugas8
# atau
adb uninstall com.example.tugas8 && adb install -r tugas8-debug.apk
```

`pm clear` menghapus data **dan** status izin aplikasi. Setelah itu, menekan
`Ambil foto bukti` memunculkan dialog sistem lagi.

Bukti (`emulator-5554`): `bukti/bagian3-q4-dialog-muncul-lagi.png` menunjukkan
dialog `Allow Tugas 8 to take pictures and record video?` kembali tampil sesudah
`pm clear` dan satu ketukan pada tombol.

Catatan: cukup `pm clear` untuk uji izin; tidak perlu uninstall kalau hanya ingin
mengulang dialog.
