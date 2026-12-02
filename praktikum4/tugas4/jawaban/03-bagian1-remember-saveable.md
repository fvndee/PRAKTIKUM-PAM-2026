# Bagian 1 - Q3: `remember` vs `rememberSaveable` saat rotasi emulator Android

## Skenario

Isi `remember = "ingat"`, `rememberSaveable = "save"`, lalu putar emulator
(`adb shell settings put system user_rotation 1`).

## Hasil

| Kolom | Sebelum putar | Sesudah putar |
|---|---|---|
| `remember` | `ingat` | **kosong** |
| `rememberSaveable` | `save` | **`save`** |

Bukti: `bukti/bagian1-q3-sebelum-putar.png`, `bukti/bagian1-q3-setelah-putar.png`.

## Kenapa

Saat orientasi berubah, Android menghancurkan Activity lama lalu membuat Activity
baru (karena manifest tidak memasang `android:configChanges`). Proses aplikasi tetap
hidup; yang dibuang adalah objek Activity beserta komposisi Compose-nya.

- `remember` menyimpan nilai di slot tabel komposisi. Tabel itu milik komposisi lama,
  jadi ikut mati bersama Activity. Nilai kembali ke default `""`.
- `rememberSaveable` menyimpan nilai ke `SavedStateRegistry`/`Bundle` Activity
  (`onSaveInstanceState`). Bundle itu diserahkan ke Activity baru, sehingga nilai
  dipulihkan. Ini bisa karena `String` termasuk tipe yang bisa masuk Bundle
  (Parcelable/Serializable/primitif). Objek kompleks butuh `Saver` sendiri.
- `ViewModel` adalah pilihan ketiga: hidup di `ViewModelStore` yang tidak ikut dibuang
  saat Activity dibuat ulang, jadi cocok untuk state + logika dan data.

Kesimpulan: untuk state sederhana yang harus selamat dari rotasi/proses mati,
`rememberSaveable` cukup. Untuk state yang punya aturan bisnis dan sumber data,
tempatnya di `ViewModel` (Bagian 3).
