package com.example.tugas6

import kotlinx.serialization.json.Json

private const val JSON_KUNCI_TAMBAHAN =
    """{"id":1,"title":"AC mati","body":"Ruang panas","userId":1,"status":"Diproses","petugas":"Pak Joko"}"""

/**
 * Bukti untuk Bagian 2 Q4: server mengirim key yang tidak ada di DTO.
 * Hasil kedua percobaan dicatat ke Logcat tag `P6_Q4BUKTI`.
 */
internal fun ujiJsonKunciTambahan() {
    val biasanya = runCatching {
        Json.decodeFromString<com.example.tugas6.model.LaporanDto>(JSON_KUNCI_TAMBAHAN)
    }
    android.util.Log.i(
        "P6_Q4BUKTI",
        "tanpa ignoreUnknownKeys -> ${biasanya.exceptionOrNull()?.javaClass?.simpleName ?: "berhasil"}",
    )
    val longgar = runCatching {
        Json { ignoreUnknownKeys = true }
            .decodeFromString<com.example.tugas6.model.LaporanDto>(JSON_KUNCI_TAMBAHAN)
    }
    android.util.Log.i(
        "P6_Q4BUKTI",
        "dengan ignoreUnknownKeys -> ${longgar.getOrNull()}",
    )
}
