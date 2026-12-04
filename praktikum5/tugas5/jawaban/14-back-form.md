# Uji tombol Back Android saat Form terbuka

## Kode

`Tugas5App` memasang satu handler di level aplikasi, aktif hanya ketika rute
aktif adalah `RuteForm`:

```kotlin
BackHandler(enabled = tujuan?.hasRoute(RuteForm::class) == true) {
    if (nav.previousBackStackEntry != null) nav.popBackStack()
}
```

Tidak ada handler kedua di dalam `composable<RuteForm>`.

## Hasil uji

1. Versi pertama menaruh `BackHandler` di dalam `composable<RuteForm>`.
   Menekan Back sistem tidak menutup Form; layar tetap di Form.
   Bukti: `bagian3-back-form-sebelum.png`.
2. Setelah handler dipindah ke level `Tugas5App` dan APK dipasang ulang,
   menekan Back menutup Form dan kembali ke layar sebelumnya.
   Bukti: `bagian3-back-form-sesudah.png`.

## Kenapa

`BackHandler` hanya menangkap Back bila berada di hierarki komposisi yang
sedang aktif. Handler yang terpasang di dalam destination Form ikut dibuat dan
dibuang bersama konten Form, sehingga tidak menangkap event pada build pertama.
Handler di level `Tugas5App` hidup bersama komposisi aplikasi dan bisa
mengambil alih Back selama rute Form aktif.

`enabled` membatasi pengambilalihan itu ke rute Form; di layar lain Back tetap
memakai perilaku bawaan navigasi.
