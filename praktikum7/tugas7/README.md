# Tugas 7 - Penyimpanan Lokal dan Offline-first

## Skema SQLDelight (`src/commonMain/sqldelight/.../Laporan.sq`)

```sql
CREATE TABLE LaporanEntity (
    id INTEGER NOT NULL PRIMARY KEY,
    judul TEXT NOT NULL,
    lokasi TEXT NOT NULL,
    deskripsi TEXT NOT NULL,
    status TEXT NOT NULL,
    petugas TEXT
);

CREATE TABLE Draf (
    id INTEGER NOT NULL PRIMARY KEY,
    judul TEXT NOT NULL,
    lokasi TEXT NOT NULL,
    deskripsi TEXT NOT NULL
);
```

Query: `semua`, `byId`, `simpan`, `hapusSemua`, `simpanDraf`, `ambilDraf`,
`hapusDraf`. Driver: `AndroidSqliteDriver` (Android), `JdbcSqliteDriver` (Desktop)
lewat `expect/actual DriverFactory`.

## Alur offline-first

```text
Layar  ->  Flow query SQLDelight  ->  daftar
                 ^
        segarkan() dari REST API (Ktor)
```

- Layar **selalu** membaca database, bukan hasil request langsung.
- `segarkan()` mengambil data server dulu; transaksi hapus+simpan baru dijalankan
  setelah request berhasil. Kalau gagal, cache lama tetap utuh.
- Draf form ditulis otomatis (debounce 500 ms) dan dipulihkan saat form dibuka.

## Bukti

| Hal | Bukti |
| --- | --- |
| Daftar tetap tampil saat mode pesawat | `bukti/bagian3-q2-offline-daftar-tetap.png` |
| Pesan offline + data lama | `bukti/bagian3-q2-offline-dengan-pesan.png` |
| Draf kembali setelah app dibuka ulang | `bukti/bagian3-q3-draf-setelah-buka-ulang.png` |
| Laporan tersimpan setelah kirim | `bukti/bagian3-q3-setelah-kirim.png` |
| Hasil `executeAsList()` dua simpan | `bukti/bagian2-q4-hasil-query.png`, `bagian2-q4-query-output.txt` |

## Temuan saat uji

ID laporan baru sempat memakai `System.currentTimeMillis()`; nilai itu meluap
saat dipersempit ke `Int` sehingga baris baru bisa menimpa baris lain. Sekarang
dipakai `max(id) + 1`.

## Menjalankan

```powershell
$env:JAVA_HOME="C:\Program Files\Android\Android Studio\jbr"
.\gradlew.bat :assembleDebug
adb install -r build\outputs\apk\debug\tugas7-debug.apk
adb shell am start -n com.example.tugas7/.MainActivity
```
