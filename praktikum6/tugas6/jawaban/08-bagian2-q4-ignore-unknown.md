# Bagian 2 Q4 - Matikan `ignoreUnknownKeys`, catat error

JSON uji (server mengirim `status` dan `petugas` yang tidak ada di DTO):

```json
{"id":1,"title":"AC mati","body":"Ruang panas","userId":1,"status":"Diproses","petugas":"Pak Joko"}
```

Hasil di emulator, `bukti/bagian2-q4-logcat-ignore-unknown.txt`:

```text
I P6_Q4BUKTI: tanpa ignoreUnknownKeys -> JsonDecodingException
I P6_Q4BUKTI: dengan ignoreUnknownKeys -> LaporanDto(id=1, title=AC mati, body=Ruang panas, userId=1)
```

Tanpa `ignoreUnknownKeys`, satu key tambahan dari server menggagalkan seluruh
deserialisasi (`JsonDecodingException`, turunan `SerializationException`), jadi
layar ikut gagal walaupun data yang dibutuhkan sebenarnya lengkap.

Dengan `ignoreUnknownKeys = true`, key yang tidak dikenal dilewati dan DTO tetap
terbentuk. Karena itu `jsonLaporan` di `HttpClientFactory.kt` memakai opsi itu.
