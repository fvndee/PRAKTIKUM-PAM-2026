package com.example.tugas9.ai

import kotlinx.coroutines.delay

/** Selalu gagal; memastikan layar menampilkan Gagal tanpa crash. */
class AsistenGagal : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        delay(800)
        return Result.failure(IllegalStateException("AI gagal (uji)"))
    }
}
