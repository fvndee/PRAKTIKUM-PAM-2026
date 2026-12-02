# Bagian 3 Q1 — `KartuLaporan` dengan parameter `ringkas` dan `onKlik`, tiga cara pakai

`commonMain/kotlin/com/example/tugas3/ui/components/KartuLaporan.kt`

```kotlin
@Composable
fun KartuLaporan(
    laporan: Laporan,
    ringkas: Boolean = false,
    onKlik: () -> Unit = {},
)
```

| Cara pakai | Hasil |
|---|---|
| `KartuLaporan(laporan)` | kartu penuh: foto + label status + judul + lokasi |
| `KartuLaporan(laporan, ringkas = true)` | satu baris: judul + label status, untuk notifikasi |
| `KartuLaporan(laporan, onKlik = { buka(laporan.id) })` | kartu penuh yang bisa diketuk |

## Kenapa tiga cara dari satu komponen

Satu komponen, banyak pemakaian — persis slide "Parameter membuat komponen bisa dipakai ulang". Versi penuh dipakai di `LayarDaftar`. Versi ringkas dipakai di tempat yang sempit (notifikasi, riwayat, ringkasan). Versi beraksi dipakai saat kartu harus membuka detail.

Kuncinya: **parameter berdefault**. Pemanggil yang hanya butuh kartu tidak perlu menulis `ringkas = false` dan `onKlik = {}`. Kalau tiap parameter wajib, tiga pemakaian berbeda akan memaksa tiga fungsi terpisah, atau pemanggil menulis argumen kosong yang membingungkan.

## Kenapa `onKlik`, bukan navigasi di dalam

Komponen tidak tahu apa yang terjadi saat diklik. Ia hanya memanggil `onKlik()`. Pemanggil yang memutuskan: layar daftar mengirim `{ onPilih(laporan) }`, layar notifikasi tidak mengirim apa pun (default `{}`), layar detail bisa membuka `buka(laporan.id)`. Ini membuat `KartuLaporan` tidak perlu bergantung pada navigasi, dan bisa dipakai di proyek lain tanpa mengubah isinya.

Sama untuk `ringkas`: komponen tidak memilih sendiri kapan harus ringkas. Pemanggil yang tahu ruangnya sempit; komponen hanya menyediakan bentuknya.

## `onKlik` lewat `Modifier.clickable`

```kotlin
Card(modifier = Modifier.fillMaxWidth().clickable(onClick = onKlik))
```

`clickable` dipasang pada `Card`, bukan pada `Text` di dalamnya, supaya seluruh permukaan kartu bisa diketuk — termasuk area foto dan lokasi. Kalau diletakkan di `Text` judul saja, pengguna harus mengetuk tepat di teks, dan itu terasa rusak.

Bukti: `bukti/android-bagian3.png`, `bukti-desktop/android-bagian3.png`, dan `bukti/android-daftar.png` (20 kartu penuh di daftar).
