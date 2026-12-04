# Bagian 2 Q3 - `buatClient()` dan kelas API

`data/HttpClientFactory.kt`:

```kotlin
expect fun platformHttpClient(): HttpClient

fun createHttpClient(): HttpClient = platformHttpClient().config {
    install(ContentNegotiation) { json(Json) }
}
```

`actual` Android memakai `HttpClient(OkHttp)`, Desktop memakai `HttpClient(CIO)`.
Client dibuat sekali per aplikasi, bukan per layar.

`data/ApiLaporan.kt` menyediakan lima operasi:

| Fungsi | Method + endpoint |
| --- | --- |
| `semua()` | `GET /posts` |
| `satu(id)` | `GET /posts/{id}` |
| `tambah(dto)` | `POST /posts` |
| `ubah(id, dto)` | `PUT /posts/{id}` |
| `hapus(id)` | `DELETE /posts/{id}` |

`body()` menentukan tipe hasil deserialisasi; `POST`/`PUT` mengirim JSON lewat
`contentType` dan `setBody`.
