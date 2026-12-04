# Bagian 1 - HTTP, REST, dan JSON

1. `GET /posts` mengambil seluruh data, `GET /posts/1` mengambil satu data.
Status `200` berarti berhasil; body berisi JSON.
2. `/users/1` mengembalikan `200` karena data ada. `/users/999` mengembalikan
`404` karena resource tidak ditemukan. Body error biasanya berisi pesan berbeda;
status menunjukkan hasil secara ringkas.
3. REST memisahkan alamat resource dan aksi. `GET` membaca, `POST` membuat,
`PUT` memperbarui, dan `DELETE` menghapus.
4. `301` adalah redirect permanen. Client mengikuti alamat baru atau menampilkan
hasil redirect sesuai konfigurasi.
