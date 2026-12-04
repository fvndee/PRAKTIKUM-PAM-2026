# Tugas 8 - Fitur Khusus Platform

Modul KMP Android + Desktop untuk Pertemuan 8 (expect/actual, interface,
izin kamera).

## Isi

| Fitur | commonMain | Android | Desktop |
| --- | --- | --- | --- |
| Getar | `expect fun getar()` | `Vibrator`/`VibratorManager`, 200 ms | cetak `Desktop tidak mendukung getar` |
| Gedung terdekat | `gedungTerdekat()` + 4 gedung | sama (kode bersama) | sama (kode bersama) |
| Kabar status | `interface Pemberitahu` | `NotificationManagerCompat` | cetak `[Notifikasi] ...` |
| Foto bukti | `expect fun TombolFoto()` | izin `CAMERA` + `TakePicturePreview` | tanpa kamera, `onFoto(null)` |
| Versi palsu | `PemberitahuPalSu`, `PengambilFotoPalSu` | - | - |

## Status uji

- Android (`emulator-5554`): getar, gedung terdekat, kabar status, dialog izin
  kamera, penolakan sekali dan dua kali, tombol `Buka Pengaturan`, dan dialog
  ulang setelah `pm clear` — bukti di `bukti/`.
- Jalur izin **diberikan** belum terekam: emulator tidak punya aplikasi kamera,
  jadi yang tertangkap baru dialog izinnya.
- Desktop: `:desktopJar` berhasil. Perilaku desktop adalah cetak ke konsol dan
  `onFoto(null)`; belum dijalankan dengan tangkapan layar pada sesi ini.

## Menjalankan

```bash
# Android
./gradlew :assembleDebug
adb install -r build/outputs/apk/debug/tugas8-debug.apk

# Desktop
./gradlew :run
```

## Jawaban

Ada di `jawaban/01..13`.
