package com.example.tugas6.data

import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

expect fun platformHttpClient(): HttpClient

/** JSON untuk request dan response; dipakai juga oleh uji di MainActivity. */
val jsonLaporan = Json { ignoreUnknownKeys = true }

/** Satu HttpClient untuk seluruh aplikasi; engine dipilih per platform. */
fun createHttpClient(): HttpClient = platformHttpClient().config {
    install(ContentNegotiation) { json(jsonLaporan) }
    install(Logging) { level = LogLevel.INFO }
    install(HttpTimeout) { requestTimeoutMillis = 10_000 }
    expectSuccess = true
}
