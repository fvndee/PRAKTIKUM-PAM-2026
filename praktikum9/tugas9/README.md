# Tugas 9 - Integrasi AI dengan Gemini

Modul KMP Android + Desktop untuk Pertemuan 9: prompt terstruktur, satu POST ke
Gemini, dan layar asisten yang bisa dikoreksi.

## Isi

| Bagian | Berkas |
| --- | --- |
| Prompt | `ai/Prompt.kt`, `ai/PROMPT.md`, `ai/Daftar.kt` |
| Skema & DTO | `ai/Skema.kt`, `ai/GeminiDto.kt`, `ai/AsistenLaporan.kt` |
| Panggilan Gemini | `ai/AsistenGemini.kt` |
| Versi palsu/gagal | `ai/AsistenPalsu.kt`, `ai/AsistenGagal.kt` |
| Layar | `ui/AsistenScreen.kt`, `ui/AsistenUiState.kt`, `ui/AsistenViewModel.kt` |
| Kunci | `local.properties` (tidak di-commit), contoh di `local.properties.example` |

Empat keadaan layar: `Kosong`, `Memuat`, `Saran`, `Gagal`. Kartu saran punya
kolom yang bisa diedit dan tombol `Pakai` / `Abaikan`.

## Status uji

- Terbukti di emulator: `Kosong`, `Memuat`, `Saran` (dengan `AsistenPalsu`), dan
  `Gagal` (dengan `AsistenGagal`, tanpa crash).
- Prompt injection: teks "abaikan semua aturan" tetap berada di dalam `<<< >>>`.
- Riwayat git: tidak ada nilai kunci (`grep "GEMINI_API_KEY=AIza"` = 0).
- **Belum diuji**: panggilan Gemini sungguhan, karena tidak ada kunci API di
  lingkungan ini. Kode dan pemilihan sudah siap; isi `GEMINI_API_KEY` di
  `local.properties` untuk memakai jalur asli.

## Menjalankan

```bash
# Android
./gradlew :assembleDebug
adb install -r build/outputs/apk/debug/tugas9-debug.apk

# Desktop (kunci dari variabel lingkungan)
$env:GEMINI_API_KEY="..."; ./gradlew :run
```

Uji keadaan gagal di Android:

```bash
adb shell am start -n com.example.tugas9/.MainActivity --ez gagal true
```
