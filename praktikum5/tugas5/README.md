# Tugas 5 - Navigasi Antar Layar

Aplikasi KMP (Android + Desktop) dengan lima tujuan di satu `NavHost`.

## Rute

| Rute | Isi |
| --- | --- |
| `RuteBeranda` | daftar laporan + tombol tambah |
| `RuteDetail(id: Int)` | detail; memuat sendiri lewat `DetailViewModel` |
| `RuteForm` | form laporan baru |
| `RuteAsisten` | tab contoh penyimpanan state |
| `RuteProfil` | tab profil |

Semua rute `@Serializable`, jadi argumen diperiksa saat kompilasi.

## Perilaku

- `pindahTab` memakai `popUpTo(startDestination) { saveState = true }`,
  `launchSingleTop`, dan `restoreState` supaya tumpukan tab tidak menumpuk.
- Tombol Back Android saat form terbuka ditangani `BackHandler` di level
  `Tugas5App` (lihat `jawaban/14-back-form.md`).
- Detail punya tiga keadaan: `Memuat`, `Ada`, `TidakDitemukan`.

## Bukti

Semua di `bukti/`; penjelasan tiap soal di `jawaban/01` sampai `14`.

## Menjalankan

```powershell
$env:JAVA_HOME="C:\Program Files\Android\Android Studio\jbr"
.\gradlew.bat :assembleDebug          # APK Android
.\gradlew.bat :run                    # aplikasi Desktop
```
