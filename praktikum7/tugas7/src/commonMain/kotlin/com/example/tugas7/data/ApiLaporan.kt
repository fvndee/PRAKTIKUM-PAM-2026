package com.example.tugas7.data

import com.example.tugas7.model.LaporanDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class ApiLaporan(private val client: HttpClient) {
    private val baseUrl = "https://jsonplaceholder.typicode.com"

    suspend fun semua(): List<LaporanDto> = client.get("$baseUrl/posts").body()
    suspend fun satu(id: Int): LaporanDto = client.get("$baseUrl/posts/$id").body()
    suspend fun tambah(data: LaporanDto): LaporanDto = client.post("$baseUrl/posts") {
        contentType(ContentType.Application.Json)
        setBody(data)
    }.body()
    suspend fun ubah(id: Int, data: LaporanDto): LaporanDto = client.put("$baseUrl/posts/$id") {
        contentType(ContentType.Application.Json)
        setBody(data)
    }.body()
    suspend fun hapus(id: Int) { client.delete("$baseUrl/posts/$id") }
}

