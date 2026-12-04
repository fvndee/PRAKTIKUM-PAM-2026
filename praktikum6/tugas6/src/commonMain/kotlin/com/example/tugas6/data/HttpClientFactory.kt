package com.example.tugas6.data

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

expect fun platformHttpClient(): HttpClient

/** Satu HttpClient untuk seluruh aplikasi; engine dipilih per platform. */
fun createHttpClient(): HttpClient = platformHttpClient().config {
    install(ContentNegotiation) {
        json(Json)
    }
}
