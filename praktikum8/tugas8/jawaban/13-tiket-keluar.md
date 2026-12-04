# Tiket keluar P8

## 1. Kenapa kode kamera tidak bisa ditulis di commonMain

`commonMain` dikompilasi untuk semua target dan hanya boleh memakai API yang ada
di semuanya. `CameraX`, `TakePicturePreview`, dan `android.content.Context` hanya
ada di Android SDK, jadi menaruhnya di `commonMain` langsung gagal
(`Unresolved reference 'android'`, sudah dicoba di Bagian 1 Q1). Solusinya:
kebutuhan ditulis sebagai `expect`/`interface`, implementasinya per platform.

## 2. Apa yang harus dilakukan aplikasi saat izin ditolak

- Tetap berfungsi: laporan masih bisa dikirim tanpa foto; jangan mengunci layar.
- Jelaskan dengan spesifik: tulis bahwa foto membantu petugas melihat kerusakan.
- Setelah ditolak permanen, tawarkan `Buka Pengaturan` dan jangan memaksa dialog
  yang sudah tidak akan muncul (`USER_FIXED`).
- Jangan mengulang permintaan terus-menerus; hormati pilihan pengguna.

## 3. Di mana izin dideklarasikan

| Platform | Tempat | Contoh |
| --- | --- | --- |
| Android | `androidMain/AndroidManifest.xml` | `<uses-permission android:name="android.permission.CAMERA" />` |
| iOS | `iosApp/iosApp/Info.plist` | `NSCameraUsageDescription` = alasan pemakaian kamera |

Android meminta izin sekali lagi saat runtime (Android 6+); iOS menampilkan
dialog sistem sekali dan sesudahnya hanya lewat Pengaturan.
