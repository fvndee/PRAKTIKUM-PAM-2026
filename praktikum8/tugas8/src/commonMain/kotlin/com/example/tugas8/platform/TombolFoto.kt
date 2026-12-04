package com.example.tugas8.platform

import androidx.compose.runtime.Composable

/**
 * Tombol ambil foto bukti. Implementasi Android meminta izin CAMERA lalu
 * membuka kamera; desktop memilih berkas. Hasil null berarti tanpa foto.
 */
@Composable
expect fun TombolFoto(onFoto: (ByteArray?) -> Unit)
