# Bagian 1 Q3 - Satu fitur untuk tema kelompok

Tema kelompok dipilih: **kamera untuk foto bukti laporan**.

| Kebutuhan | Android | iOS | Desktop JVM |
| --- | --- | --- | --- |
| Ambil foto | `TakePicturePreview` (Activity Result Contract) | `UIImagePickerController` | Tidak ada kamera bawaan; pengguna memilih berkas |
| Izin | `android.permission.CAMERA` di manifest + permintaan runtime | `NSCameraUsageDescription` di `Info.plist` + dialog sistem | Umumnya tidak ada izin |
| Hasil | `Bitmap` kecil, dikompres ke `ByteArray` | `UIImage` lalu `jpegData` | `BufferedImage`/berkas pilihan |
| Saat ditolak | Laporan tetap terkirim tanpa foto | Sama | Sama |

Alasan memilih kamera: masalah minggu ini memang foto bukti yang belum bisa
diambil, dan fitur ini memaksa ketiga pola platform dipakai sekaligus (izin,
API khusus, dan fallback desktop).

`commonMain` tidak boleh menyebut kelas di tabel ini karena
`TakePicturePreview`, `UIImagePickerController`, dan `FileDialog` hanya ada di
SDK masing-masing.
