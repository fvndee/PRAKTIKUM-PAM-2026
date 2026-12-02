# Bagian 2 Q1 — `LayarDaftar` dengan `spacedBy`, `SpaceBetween`, `Center`

`commonMain/kotlin/com/example/tugas3/HalamanAlignment.kt` menyusun tiga `Column` dengan tinggi dan isi identik, hanya `verticalArrangement` yang berbeda.

| `verticalArrangement` | Yang terjadi (lihat tangkapan) |
|---|---|
| `spacedBy(12.dp)` | tiga kotak menempel atas, jarak seragam 12 dp, sisa ruang menggantung di bawah |
| `SpaceBetween` | kotak pertama di puncak, terakhir di dasar, jarak di antara mereka melebar otomatis |
| `Center` | ketiga kotak dikelompokkan rapat di tengah tinggi kolom |

## Kenapa hasilnya beda padahal isinya sama

`verticalArrangement` bukan "jarak" biasa. Ia mengatur **dua hal sekaligus**: sisa ruang yang tidak terpakai ditaruh di mana, dan apakah ruang itu diselipkan **di antara** anak atau di luar anak.

- `spacedBy` hanya menetapkan jarak tetap antar anak. Sisa ruang tetap tinggal di ujung bawah.
- `SpaceBetween` mengambil sisa ruang lalu membagikannya ke celah-celah antar anak. Cocok untuk bar navigasi atau tombol atas–bawah.
- `Center` mengabaikan celah antar anak yang tetap, dan meletakkan seluruh kelompok di tengah. Cocok untuk layar kosong, status "belum ada data", atau splash.

Yang tidak bisa dilakukan ketiganya: mengatur anak di dalam ruang sempit sekaligus mendorong ke tepi. Untuk itu dipakai `Top`/`Bottom`/`Bottom`+`CenterHorizontally`, atau `Modifier.weight` pada anak.

Bukti: `bukti-desktop/android-alignment.png` — tiga panel bertumpuk, jelas terlihat bedanya. Di Android hasilnya identik karena tata letak datang dari kode yang sama di `commonMain`.

## Catatan praktis

Untuk `LayarDaftar` yang berisi daftar panjang, pilih `spacedBy(12.dp)` pada `LazyColumn`, bukan `SpaceBetween`. `SpaceBetween` pada daftar yang bisa digulir menghasilkan jarak yang tidak masuk akal begitu isinya melebihi tinggi layar.
