# Bagian 2 - Q3: `pindahTab` dengan `popUpTo`, `saveState`, `restoreState`

## Kode (`App.kt`)

```kotlin
private fun NavHostController.pindahTab(rute: Any) {
    navigate(rute) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
```

Menu bawah memanggil `nav.pindahTab(tab.rute)`.

Arti tiap opsi:

| Opsi | Akibat |
| --- | --- |
| `popUpTo(startDestination) { saveState = true }` | entri tab lama dibuang sampai Beranda, tapi state-nya disimpan |
| `launchSingleTop = true` | mengetuk tab yang sedang aktif tidak membuat entri kembar |
| `restoreState = true` | saat tab dibuka lagi, state yang disimpan tadi dipulihkan |

## Hasil 1: state tab bertahan

1. Buka `Asisten`, ketuk `Tambah` tiga kali -> `Penghitung: 3`.
   Bukti: `bukti/bagian2-q3-asisten-3.png`.
2. Pindah ke `Profil`. Bukti: `bukti/bagian2-q3-profil.png`.
3. Kembali ke `Asisten`.

Hasil: `Penghitung: 3`, bukan 0.
Bukti: `bukti/bagian2-q3-kembali-asisten-tetap-3.png`.

## Hasil 2: jumlah Back untuk keluar

Urutan sama seperti Q2: Beranda -> Asisten -> Profil.

| Tekanan Back | Yang tampil | Bukti |
| --- | --- | --- |
| ke-1 | Beranda | `bukti/bagian2-q3-back1-beranda.png` |
| ke-2 | aplikasi keluar | `bukti/bagian2-q3-back2-keluar.txt` |

Sekarang cukup **dua** tekanan Back, turun dari tiga pada Q2. Back stack hanya
berisi `[Beranda, tab yang sedang aktif]`, bukan riwayat semua tab.

## Kenapa `saveState` dan `restoreState` harus berpasangan

- `saveState` di `popUpTo` menyimpan keadaan entri yang dibuang.
- `restoreState` di `navigate` mengambil keadaan itu kembali.

Kalau hanya `saveState` tanpa `restoreState`, state disimpan tapi tidak pernah
dipakai, sehingga penghitung kembali ke 0. Itu yang diuji di Q4.
