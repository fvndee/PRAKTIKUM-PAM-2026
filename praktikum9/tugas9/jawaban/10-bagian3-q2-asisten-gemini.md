# Bagian 3 Q2 - `AsistenGemini` dan ganti baris pembuatan

## Yang ditambahkan

```kotlin
class AsistenGemini(
    private val kunci: String,
    engine: HttpClientEngine,
    private val model: String = "gemini-2.5-flash",
) : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> = runCatching {
        val jawab: GeminiResponse = client.post(URL) {
            parameter("key", kunci)
            contentType(ContentType.Application.Json)
            setBody(GeminiRequest(
                contents = listOf(Content(parts = listOf(Part(susunPrompt(isi))))),
                generationConfig = GenerationConfig("application/json", SKEMA_SARAN),
            ))
        }.body()

        val teks = jawab.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
            ?: error("Gemini tidak memberi jawaban")

        Json.decodeFromString<SaranLaporan>(teks)
    }
}
```

## Satu baris yang berubah di titik masuk

| Sebelum | Sesudah |
| --- | --- |
| `Tugas9App(AsistenPalsu())` | `if (kunci.isBlank()) Tugas9App(AsistenPalsu()) else Tugas9App(AsistenGemini(kunci, OkHttp.create()))` |

Pemilihan ini ada di `MainActivity` (Android) dan `main()` (Desktop), **bukan**
di layar atau ViewModel. `AsistenViewModel` tetap hanya mengenal
`AsistenLaporan`, jadi tidak ada satu baris pun di UI yang berubah.

## Perbandingan hasil

| Aspek | `AsistenPalsu` | `AsistenGemini` |
| --- | --- | --- |
| Sumber | konstanta `AC / GKU 1 / Sedang` | jawaban model sesuai deskripsi |
| Waktu | tetap ±1 detik | tergantung jaringan (bisa lebih lama) |
| Gagal | tidak pernah | bisa: jaringan, 429, kunci salah, JSON rusak |
| Butuh kunci | tidak | ya (`local.properties` / env) |
| Kegunaan | mengembangkan layar & unit test | produksi |

## Catatan uji

Kunci API tidak tersedia di lingkungan ini, jadi jalur Gemini belum dijalankan
end-to-end. Yang terbukti: `AsistenGemini` ikut terkompilasi untuk Android dan
Desktop, dan aplikasi otomatis memakai `AsistenPalsu` ketika
`GEMINI_API_KEY` kosong (bukti `bagian2-q1-kunci-terbaca.txt`). Begitu kunci
diisi di `local.properties`, jalur yang sama langsung memakai Gemini tanpa
mengubah layar.
