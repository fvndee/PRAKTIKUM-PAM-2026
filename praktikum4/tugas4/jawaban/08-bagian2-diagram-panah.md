# Bagian 2 - Q4: diagram panah "state turun, event naik" untuk form

```mermaid
flowchart TD
    subgraph Form["FormLaporan (pemilik state)"]
        S["judul / lokasi / deskripsi<br/>ingatan: remember + mutableStateOf"]
        K["tombol Kirim<br/>enabled = judul & lokasi terisi"]
    end

    subgraph Anak["KolomTeks (stateless)"]
        T1["KolomTeks Judul<br/>value = judul"]
        T2["KolomTeks Lokasi<br/>value = lokasi"]
        T3["KolomTeks Deskripsi<br/>value = deskripsi"]
    end

    S -- "state turun: value" --> T1
    S -- "state turun: value" --> T2
    S -- "state turun: value" --> T3

    T1 -- "event naik: onValueChange(it)" --> S
    T2 -- "event naik: onValueChange(it)" --> S
    T3 -- "event naik: onValueChange(it)" --> S

    S -- "state turun: bisaKirim" --> K
    K -- "event naik: onClick" --> S
```

## Cara membaca

- **Panah ke bawah (state turun):** `FormLaporan` mengirim nilai saat ini ke
  `KolomTeks` lewat parameter `value`. Anak hanya menggambar, tidak menyimpan apa pun.
- **Panah ke atas (event naik):** saat pengguna mengetik, anak memanggil
  `onValueChange(teksBaru)`. Yang mengubah `judul` tetap `FormLaporan`, bukan anak.
- **Panah tombol:** tombol Kirim menerima `enabled` dari state yang sama dan
  mengirim `onClick` ke atas. Karena semua membaca satu sumber (`judul`, `lokasi`,
  `deskripsi`), tidak mungkin tombol aktif padahal kolom kosong.

Kontras dengan Q3: kalau state diletakkan di `KolomTeks` (stateful), panah ke atas
hilang. Form tidak lagi punya salinan nilai, jadi pratinjau dan tombol tidak bisa
membacanya. Itulah alasan aturan "state turun, event naik": satu pemilik state,
banyak anak stateless.
