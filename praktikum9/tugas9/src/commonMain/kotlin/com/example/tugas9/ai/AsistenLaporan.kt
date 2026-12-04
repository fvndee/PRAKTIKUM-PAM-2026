package com.example.tugas9.ai

import kotlinx.serialization.Serializable

@Serializable
data class SaranLaporan(
    val kategori: String,
    val gedung: String,
    val urgensi: String,
    val alasan: String = "",
)

/** Satu kontrak, dua implementasi: palsu untuk pengembangan, Gemini untuk asli. */
interface AsistenLaporan {
    suspend fun sarankan(isi: String): Result<SaranLaporan>
}
