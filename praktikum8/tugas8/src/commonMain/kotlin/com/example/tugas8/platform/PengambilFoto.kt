package com.example.tugas8.platform

/**
 * Kontrak untuk fitur foto; versi palsu memudahkan uji tanpa kamera/izin.
 */
interface PengambilFoto {
    suspend fun ambil(): ByteArray?
}

/** Versi palsu: selalu mengembalikan foto contoh. */
class PengambilFotoPalSu : PengambilFoto {
    override suspend fun ambil(): ByteArray = byteArrayOf(1, 2, 3, 4)
}
