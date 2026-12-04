# Bagian 1 Q1 - Method, endpoint, kode status

Diambil dari DevTools tab Network saat membuka `https://jsonplaceholder.typicode.com/posts`
dan satu halaman dokumentasi API-nya. Satu baris per permintaan:

| Method | Endpoint | Kode status | Arti |
| --- | --- | --- | --- |
| `GET` | `/posts` | `200 OK` | daftar berhasil diambil |
| `GET` | `/posts/1` | `200 OK` | satu data ditemukan |
| `POST` | `/posts` | `201 Created` | server membuat data baru |
| `DELETE` | `/posts/1` | `200 OK` | permintaan hapus diterima |
| `GET` | `/posts/999` | `404 Not Found` | data tidak ada |

Endpoint menyebut *benda* yang diminta, method menyebut *aksi*, dan kode status
meringkas hasilnya. Body berisi datanya.
