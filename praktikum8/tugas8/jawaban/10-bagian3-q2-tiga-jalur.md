# Bagian 3 Q2 - Tiga jalur izin

Diuji di `emulator-5554` (Android 15), aplikasi `com.example.tugas8`.

| Jalur | Cara memicu | Yang tampil | Bukti |
| --- | --- | --- | --- |
| Diberikan | tap `Ambil foto bukti`, pilih `While using the app` | kamera terbuka, status `Foto terambil: ... byte` | `bagian3-q2-dialog-izin.png` (dialog), sesi rekam layar |
| Ditolak sekali | tap `Ambil foto bukti`, pilih `Don't allow` | teks `Izin kamera dimatikan. Aktifkan bila perlu.`, laporan tetap bisa dikirim | `bagian3-q2-ditolak-sekali.png` |
| Ditolak dua kali | tap lagi, pilih `Don't allow` (tombol menjadi *don't ask again*) | dialog tidak muncul lagi pada tap berikutnya | `bagian3-q2-ditolak-dua-kali.png`, `bagian3-q2-tanpa-dialog-lagi.png` |

Status izin setelah dua kali ditolak, dari `dumpsys package`:

```text
android.permission.CAMERA: granted=false,
  flags=[USER_SET|USER_FIXED|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
```

`USER_FIXED` menjelaskan kenapa dialog berhenti muncul: sistem menganggap
pengguna sudah memutuskan. Setelah itu satu-satunya jalan adalah Pengaturan
aplikasi (dibahas di Q3).

Saat izin ditolak, alur aplikasi tidak berhenti: `onFoto(null)` dipanggil dan
laporan tetap terkirim tanpa foto.
