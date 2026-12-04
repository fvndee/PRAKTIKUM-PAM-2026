# Bagian 2 Q1 - DTO entitas utama

API yang dipakai: `https://jsonplaceholder.typicode.com/posts`, mewakili laporan.
JSON satu baris:

```json
{ "userId": 1, "id": 1, "title": "sunt aut facere...", "body": "quia et suscipit..." }
```

DTO menyesuaikan nama key itu (`model/LaporanDto.kt`):

```kotlin
@Serializable
data class LaporanDto(
    val id: Int,
    val title: String,
    val body: String,
    val userId: Int,
)

fun LaporanDto.keLaporan() = Laporan(
    id = id,
    judul = title,
    lokasi = "User $userId",
    deskripsi = body,
    status = "Baru",
)
```

Nama properti harus sama dengan key JSON. `@Serializable` membuat serializer
lewat plugin Kotlin Serialization. Model domain `Laporan` tetap dipakai layar,
jadi bentuk JSON server tidak bocor ke UI.
