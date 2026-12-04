package com.example.tugas10.data

data class SaranLaporan(
    val judul: String,
    val kategori: String,
)

/** Asisten yang menebak kategori laporan dari deskripsi pelapor. */
interface AsistenLaporan {
    suspend fun sarankan(isi: String): Result<SaranLaporan>
}

/** Versi palsu: meniru panggilan jaringan dengan delay 1 detik. */
class AsistenPalsu : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        kotlinx.coroutines.delay(1000)
        return Result.success(
            SaranLaporan(
                judul = "Saran untuk: ${isi.take(20)}",
                kategori = if ("AC" in isi) "Pendingin" else "Umum",
            ),
        )
    }
}
