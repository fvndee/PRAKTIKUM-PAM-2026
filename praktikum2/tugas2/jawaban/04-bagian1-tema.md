# Bagian 1 · Pertanyaan 4 — Model data tema kelompok

Tema kelompok: **LaporKampus** — pelaporan fasilitas kampus (proyektor mati, AC rusak, kursi patah).

## Entitas utama: `Laporan`

| Kolom | Tipe | Boleh kosong? | Alasan |
|---|---|---|---|
| `id` | `Int` | Tidak | Nomor laporan, wajib ada |
| `judul` | `String` | Tidak | Laporan tanpa judul tidak bisa dibaca petugas |
| `lokasi` | `String` | Tidak | Petugas harus tahu harus ke mana |
| `fotoUrl` | `String?` | **Ya** | Pelapor boleh tidak melampirkan foto |
| `status` | `StatusLaporan` | Tidak | Selalu ada, default `Baru` |

## Entitas pendukung: `Ruang`

```kotlin
data class Ruang(
    val kode: String,
    val nama: String,
    val kapasitas: Int,
    val catatan: String?,
)
```

## Kolom yang boleh kosong, dan kenapa hanya itu

Hanya `fotoUrl` (entitas utama) dan `catatan` (entitas pendukung) yang `String?`.

- `fotoUrl`: melapor tanpa foto adalah keadaan sah — banyak pelapor cuma bisa menulis. Kalau tipe dipaksa `String`, pemanggil harus mengarang URL palsu atau string kosong, dan itu bohong.
- `catatan` di `Ruang`: tidak setiap ruang punya keterangan khusus ("AC sentral", "pintu rusak"). Kosong = tidak ada keterangan, bukan data hilang.

Kolom lain sengaja non-null. `judul`, `lokasi`, `id`, dan `status` yang `null` berarti laporan itu cacat dan tidak bisa diproses; lebih baik compiler menolaknya di titik pembuatan daripada UI harus menebak-nebak nanti. Tipe `String?` memaksa setiap pemakai memeriksa `null` sebelum memanggil `.length` atau menampilkannya — itu gunanya, bukan beban.

`status` memakai sealed class `StatusLaporan` (bukan `String`) supaya status tidak bisa salah ketik ("ditolak" vs "Ditolak") dan supaya tiap status bisa membawa data sendiri.
