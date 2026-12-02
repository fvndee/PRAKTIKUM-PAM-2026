# Bagian 2 · Pertanyaan 3 — `muatDetail` dengan `withContext(Dispatchers.IO)`

```kotlin
suspend fun muatDetail(id: Int): Laporan = withContext(Dispatchers.IO) {
    ambilLaporan(id)
}
```

## Kenapa ini yang dipakai

`muatDetail` melakukan pekerjaan yang "menunggu dunia luar": jaringan, database, berkas. `Dispatchers.IO` menyediakan kumpulan thread yang dirancang untuk kerja blocking seperti itu, sehingga thread UI (`Dispatchers.Main`) tetap bebas menggambar dan menerima sentuhan. `withContext` memindahkan eksekusi ke IO untuk blok di dalamnya, lalu mengembalikan hasilnya ke pemanggil — dan karena `muatDetail` sebuah `suspend` function, pemanggil tidak perlu tahu thread mana yang dipakai.

Bentuk `= withContext(...) { ... }` dipakai karena `withContext` mengembalikan nilai blok terakhir. `try` di Kotlin juga begitu, jadi fungsi satu ekspresi ini tidak perlu `return`.

## Kenapa bukan `Dispatchers.Main`

`Main` untuk memperbarui tampilan. Kalau `ambilLaporan` yang menunggu 1000 ms dijalankan di Main, layar membeku selama itu: tombol tidak merespons, animasi berhenti. Di Android dialog "aplikasi tidak merespons" muncul setelah sekitar 5 detik, dan 1000 ms sudah cukup untuk terasa tersendat. Tabel di slide 18 memetakan ini: `Main` → tampilan, `IO` → jaringan/database/berkas, `Default` → hitungan berat CPU.

## Kenapa bukan `Dispatchers.Default`

`Default` untuk kerja CPU-bound (mengurutkan ribuan laporan, parsing). Kerja yang cuma menunggu tidak memakai CPU, jadi menaruhnya di `Default` akan menyita thread komputasi tanpa manfaat.

## Bukti jalan

```
-- muatDetail (withContext Dispatchers.IO) --
detail  : Proyektor mati
```

Fungsi mengembalikan `Laporan`, bukan `Deferred` atau `Job`, karena `withContext` menunggu blok selesai lalu mengembalikan nilainya. Pemanggil cuma menulis `val detail = muatDetail(7)` seperti fungsi `suspend` biasa.

## Catatan struktur

Pada proyek nyata, `withContext(Dispatchers.IO)` biasanya dipasang sekali di lapisan sumber data (dekat panggilan jaringan), bukan di setiap fungsi pemanggil. Di sini dipasang di `muatDetail` karena itulah yang diminta soal, dan `ambilLaporan` sendiri tetap bisa dipanggil langsung untuk pengujian.
