# Bagian 2 Q3 — `LabelStatus` dan `FotoLaporan`, urutan anak `Box`

`commonMain/kotlin/com/example/tugas3/ui/components/LabelStatus.kt`

```kotlin
@Composable
fun FotoLaporan(status: StatusLaporan, adaFoto: Boolean) {
    Box(modifier = Modifier.fillMaxWidth().height(120.dp)) {
        Box(Modifier.fillMaxSize().background(...), contentAlignment = Alignment.Center) {
            Text(if (adaFoto) "foto laporan" else "belum ada foto")
        }
        LabelStatus(status, Modifier.align(Alignment.TopEnd).padding(8.dp))
    }
}
```

## Aturan urutan anak `Box`

`Box` menumpuk anak pada sumbu Z. **Anak yang ditulis belakangan digambar paling atas.**

Karena itu urutannya harus: foto dulu, label sesudah. Kalau dibalik — label ditulis dulu, foto sesudah — foto yang akan menutupi labelnya. Hasilnya label hilang di belakang gambar, bukan karena salah ukuran atau salah warna, tetapi karena urutan penulisan.

Di kode ini: `Box { foto; label }` → label menempel di atas foto, di pojok kanan atas (`TopEnd`). Label tetap bisa dibaca karena foto berada di lapisan bawah.

## `fotoUrl` boleh kosong

`fotoUrl: String?` dari model minggu 2. `FotoLaporan` menerima `adaFoto` dan menampilkan kotak abu-abu bertuliskan "belum ada foto" bila `null`. Jadi layar tidak pernah menampilkan kotak kosong tanpa penjelasan. Ini penerapan null safety dari sisi UI, bukan hanya dari model.

## `LabelStatus`

`LabelStatus(status)` memilih warna latar dari tipe status lewat `when` yang menangani keempat subtipe `StatusLaporan` (termasuk `Ditolak`). Karena `when` atas sealed class, menambah status baru akan memaksa cabang barunya ditambahkan — tidak ada label yang jatuh ke `else` dan salah warna.

Bentuk pil (`RoundedCornerShape(50)`) + `padding(horizontal = 10.dp, vertical = 4.dp)` memberi bentuk yang sama untuk semua label, apa pun panjang teksnya.

Bukti: `bukti/android-bagian3.png` dan `bukti-desktop/android-bagian3.png`.
