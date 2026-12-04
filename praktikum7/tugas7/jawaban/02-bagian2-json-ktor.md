# Bagian 2 - JSON, DTO, dan Ktor Client

`LaporanDto` diberi `@Serializable` supaya plugin Kotlin Serialization membuat
serializer JSON. Properti DTO dicocokkan dengan key JSON server: `id`, `title`,
`body`, dan `userId`. DTO lalu dipetakan ke `Laporan`, sehingga UI tidak
bergantung pada bentuk JSON API.

Ktor dipasang di `commonMain`; engine dipasang per source set: OkHttp di Android
dan CIO di Desktop. Android juga membutuhkan izin `INTERNET`.
`ContentNegotiation` membaca JSON menjadi DTO. `ignoreUnknownKeys = true`
membuat field tambahan dari server diabaikan.

`ApiLaporan` memiliki GET semua, GET satu, POST, PUT, dan DELETE. `body()`
menentukan tipe hasil deserialisasi.
