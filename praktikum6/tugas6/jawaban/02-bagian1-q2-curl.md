# Bagian 1 Q2 - `curl -i` ke `/users/1` dan `/users/999`

Perintah dan keluaran lengkap ada di `bukti/bagian1-curl-users.txt`:

```text
curl.exe -s -i https://jsonplaceholder.typicode.com/users/1
HTTP/1.1 200 OK
Content-Type: application/json; charset=utf-8

curl.exe -s -i https://jsonplaceholder.typicode.com/users/999
HTTP/1.1 404 Not Found
Content-Type: application/json; charset=utf-8
```

| Permintaan | Kode status | Body |
| --- | --- | --- |
| `/users/1` | `200 OK` | JSON satu user (`id`, `name`, `username`, ...) |
| `/users/999` | `404 Not Found` | `{}` (kosong) |

Perbedaan status langsung memberi tahu hasil sebelum membaca body: `200` berarti
data ada, `404` berarti alamat atau id tidak dikenal server.
