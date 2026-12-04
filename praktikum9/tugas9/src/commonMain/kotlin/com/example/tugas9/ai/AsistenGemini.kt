package com.example.tugas9.ai

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

/**
 * Satu POST ke generateContent. Semua kegagalan (jaringan, kuota, kunci salah,
 * JSON rusak) dibungkus runCatching menjadi Result.failure.
 */
class AsistenGemini(
    private val kunci: String,
    engine: HttpClientEngine,
    private val model: String = "gemini-2.5-flash",
) : AsistenLaporan {

    private val client = HttpClient(engine) {
        install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
    }

    private val url =
        "https://generativelanguage.googleapis.com/v1beta/models/$model:generateContent"

    override suspend fun sarankan(isi: String): Result<SaranLaporan> = runCatching {
        val jawab: GeminiResponse = client.post(url) {
            parameter("key", kunci)
            contentType(ContentType.Application.Json)
            setBody(
                GeminiRequest(
                    contents = listOf(Content(parts = listOf(Part(susunPrompt(isi))))),
                    generationConfig = GenerationConfig(
                        responseMimeType = "application/json",
                        responseSchema = SKEMA_SARAN,
                    ),
                ),
            )
        }.body()

        val teks = jawab.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
            ?: error("Gemini tidak memberi jawaban")

        Json { ignoreUnknownKeys = true }.decodeFromString<SaranLaporan>(teks)
    }
}
