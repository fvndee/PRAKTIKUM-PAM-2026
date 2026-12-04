package com.example.tugas9.ai

import kotlinx.coroutines.delay

/** Versi palsu: tanpa kunci, tanpa kuota; dipakai mengembangkan layar. */
class AsistenPalsu : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        delay(1000)
        return Result.success(
            SaranLaporan(
                kategori = "AC",
                gedung = "GKU 1",
                urgensi = "Sedang",
                alasan = "data palsu untuk pengembangan",
            ),
        )
    }
}
