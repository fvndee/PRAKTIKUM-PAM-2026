# Bagian 2 - Q4: hanya `saveState` tanpa `restoreState`

## Perubahan

Hanya baris `restoreState = true` yang dihapus dari `pindahTab`:

```kotlin
private fun NavHostController.pindahTab(rute: Any) {
    navigate(rute) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        // restoreState = true   <-- dihapus
    }
}
```

Sisanya tidak diubah: `popUpTo` masih menyimpan state, `launchSingleTop` masih aktif.

Setelah percobaan dicatat, `restoreState = true` dipasang kembali supaya
aplikasi akhir tetap memakai konfigurasi dari Q3.

## Hasil

1. Buka `Asisten`, ketuk `Tambah` tiga kali -> `Penghitung: 3`.
   Bukti: `bukti/bagian2-q4-asisten-3.png`.
2. Pindah ke `Profil` (entri Asisten dibuang, state-nya disimpan).
3. Kembali ke `Asisten`.

Hasil: `Penghitung: 0`.
Bukti: `bukti/bagian2-q4-kembali-asisten-0.png`.

Bandingkan dengan Q3 yang masih punya `restoreState`: penghitung tetap 3.

## Kenapa

- `saveState = true` pada `popUpTo` hanya **menyimpan** keadaan entri yang dibuang
  ke sebuah entri tersimpan, tapi tidak ada yang memintanya kembali.
- `restoreState = true` pada `navigate` adalah yang **mengambil** keadaan tersimpan
  itu saat tab dibuka lagi.

Tanpa `restoreState`, tab Asisten dibuat sebagai entri baru, sehingga
`rememberSaveable` mulai dari nilai awal lagi. Datanya tidak hilang dari
penyimpanan, tapi tidak pernah dicari.

## Kesimpulan

`saveState` dan `restoreState` adalah pasangan. Satu menyimpan, satu mengambil.
Memakai salah satunya saja menghasilkan keadaan yang tidak pernah dipakai,
dan hasilnya sama seperti tidak menyimpan apa pun.
