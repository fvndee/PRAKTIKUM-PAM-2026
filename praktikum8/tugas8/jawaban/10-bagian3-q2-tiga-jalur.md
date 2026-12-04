# Bagian 3 Q2 - Tiga jalur izin

Diuji di `emulator-5554` (Android 15), aplikasi `com.example.tugas8`.

| Jalur | Cara memicu | Yang tampil | Bukti |
| --- | --- | --- | --- |
| Dialog izin | tap `Ambil foto bukti` pertama kali | `Allow Tugas 8 to take pictures and record video?` | `bagian3-q2-dialog-izin.png` |
| Ditolak sekali | pilih `Don't allow` | teks `Izin kamera dimatikan. Aktifkan bila perlu.`, laporan tetap bisa dikirim | `bagian3-q2-ditolak-sekali.png` |
| Ditolak dua kali | tap lagi, pilih `Don't allow` (tombol menjadi *don't ask again*) | dialog tidak muncul lagi pada tap berikutnya | `bagian3-q2-ditolak-dua-kali.png`, `bagian3-q2-tanpa-dialog-lagi.png` |

Jalur **diberikan** belum terekam: emulator ini tidak punya aplikasi kamera,
jadi setelah `Allow` hasil `TakePicturePreview` tidak dapat ditampilkan dan
hanya dialog izin yang sempat ditangkap. Alur kodenya sudah siap
(`kamera.launch(null)` setelah izin benar).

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
