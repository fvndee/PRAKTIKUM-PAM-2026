# Bagian 3 · Pertanyaan 3 — `SumberLaporanPalsu.pantau` memancarkan tiga status

```kotlin
interface Sumber<T> {
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
}

class SumberLaporanPalsu : Sumber<Laporan> {
    override suspend fun ambil(id: Int): Laporan {
        delay(1000)
        return contohLaporan(id)
    }

    override fun pantau(id: Int): Flow<Laporan> = flow {
        val awal = contohLaporan(id)
        emit(awal)
        delay(1500)
        emit(awal.copy(status = StatusLaporan.Diproses("Pak Joko")))
        delay(2000)
        emit(awal.copy(status = StatusLaporan.Selesai("Lampu proyektor diganti")))
    }
}
```

## Keluaran

```
-- Q3: pantau(7) memancarkan tiga status --
  7 | Proyektor mati | Menunggu petugas
  7 | Proyektor mati | Ditangani Pak Joko
  7 | Proyektor mati | Selesai: Lampu proyektor diganti
```

Total waktu 1500 + 2000 = 3500 ms, sama dengan flow `pantauStatus` di Bagian 3 Q1 — memang sumber yang sama, dibungkus sebagai implementasi `Sumber<Laporan>`.

## Kenapa pakai `copy`

`emit(awal)` lalu `emit(awal.copy(status = ...))` — bukan `awal.status = ...`. Karena `Laporan` seluruhnya `val` dan `data class`, ia tidak bisa diubah di tempat. `copy` membuat salinan baru dengan satu field diganti, sisa field ikut tersalin. Hasilnya tiap emit membawa `Laporan` berbeda yang statusnya masing-masing, dan objek `awal` tetap `Baru` sepanjang waktu.

Itu penting untuk Flow: penerima tidak bisa tiba-tiba melihat objek lama berubah status di belakang layar. Setiap nilai yang dikirim adalah potret keadaan pada saat itu. Kalau `Laporan` punya `var status`, emit pertama dan ketiga bisa menunjuk objek yang sama, dan `collect` yang menyimpan yang pertama akan ikut "berubah" tanpa pernah menerima emit — bug klasik.

## Kenapa `interface Sumber<T>` dipakai

`Sumber` adalah janji: siapa pun yang mengaku `Sumber` wajib punya `ambil` dan `pantau`. `<T>` membuat janji yang sama berlaku untuk `Laporan`, `Ruang`, `Buku`, atau entitas tema lain. Minggu 6 cukup menulis `SumberLaporanServer : Sumber<Laporan>` tanpa mengubah pemanggil — itulah gunanya kontrak ini sekarang.

`SumberLaporanPalsu` adalah implementasi latihan: `ambil` menunggu 1000 ms (seperti jaringan), `pantau` memancarkan tiga status berurutan dengan jeda, sehingga perilakunya mirip server sungguhan tanpa perlu server sungguhan.

## Bukti objek lama tidak berubah

```
-- bukti status pertama tetap Baru (objek lama tidak berubah) --
  ambil(7).status = Menunggu petugas
```

`ambil` mengembalikan `Laporan` baru berstatus `Baru`. Tidak ada sisa efek dari `pantau` sebelumnya — konsisten dengan sifat immutable + `copy`.
