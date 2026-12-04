# Bagian 2 Q2 - `Skema`, `SKEMA_SARAN`, `SaranLaporan`, `GeminiDto`

## `Skema` (`ai/Skema.kt`)

```kotlin
@Serializable
data class Skema(
    val type: String,
    val properties: Map<String, Skema>? = null,
    val items: Skema? = null,
    val enum: List<String>? = null,
    val required: List<String>? = null,
)
```

Skema ditulis sekali di Kotlin, lalu dipakai sebagai `responseSchema` pada
request. Tidak ada JSON skema terpisah yang harus disinkronkan manual.

## `SKEMA_SARAN`

```kotlin
val SKEMA_SARAN = Skema(
    type = "OBJECT",
    properties = mapOf(
        "kategori" to teks(KATEGORI),
        "gedung" to teks(GEDUNG),
        "urgensi" to teks(URGENSI),
        "alasan" to teks(),
    ),
    required = listOf("kategori", "gedung", "urgensi"),
)
```

`enum` diambil dari daftar yang sama dengan form, jadi nilai di luar daftar
ditolak model. `alasan` tidak wajib.

## `SaranLaporan`

```kotlin
@Serializable
data class SaranLaporan(
    val kategori: String,
    val gedung: String,
    val urgensi: String,
    val alasan: String = "",
)
```

Nama field harus sama dengan skema. Default `""` untuk `alasan` membuat JSON
tanpa alasan tetap bisa di-decode.

## `GeminiDto`

```kotlin
@Serializable data class Part(val text: String)
@Serializable data class Content(val parts: List<Part>)
@Serializable data class Candidate(val content: Content? = null)
@Serializable data class GeminiResponse(val candidates: List<Candidate>? = null)
@Serializable data class GenerationConfig(val responseMimeType: String, val responseSchema: Skema)
@Serializable data class GeminiRequest(val contents: List<Content>, val generationConfig: GenerationConfig)
```

Bentuk respons Gemini berlapis: `candidates -> content -> parts -> text`, dan
`text` itu sendiri masih JSON. Jadi jawaban dibaca dua kali: bungkusnya dulu,
lalu isi `text` menjadi `SaranLaporan`.
