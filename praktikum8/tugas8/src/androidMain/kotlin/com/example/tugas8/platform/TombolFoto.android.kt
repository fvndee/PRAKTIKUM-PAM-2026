package com.example.tugas8.platform

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import android.Manifest
import android.content.pm.PackageManager

/**
 * Alur izin: cek -> minta -> kalau ditolak, form tetap jalan tanpa foto.
 * Kalau izin sudah ada, RequestPermission langsung mengembalikan true.
 */
@Composable
actual fun TombolFoto(onFoto: (ByteArray?) -> Unit) {
    val context = LocalContext.current
    var ditolak by remember { mutableStateOf(false) }
    var pesan by remember { mutableStateOf<String?>(null) }

    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview(),
    ) { bitmap ->
        if (bitmap != null) {
            val out = java.io.ByteArrayOutputStream()
            bitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 70, out)
            onFoto(out.toByteArray())
            pesan = "Foto bukti terambil"
            ditolak = false
        } else {
            pesan = "Foto dibatalkan"
        }
    }

    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { boleh ->
        ditolak = !boleh
        if (boleh) {
            kamera.launch(null)
        } else {
            pesan = "Izin kamera dimatikan. Aktifkan bila perlu."
            onFoto(null)
        }
    }

    Column {
        Button(onClick = {
            val sudah = context.checkSelfPermission(Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
            if (sudah) kamera.launch(null) else izin.launch(Manifest.permission.CAMERA)
        }) {
            Text("Ambil foto bukti")
        }
        if (ditolak) {
            Spacer(Modifier.height(4.dp))
            Text(
                "Izin kamera dimatikan. Aktifkan bila perlu.",
                color = MaterialTheme.colorScheme.error,
            )
            Button(onClick = {
                // Setelah ditolak permanen dialog tidak muncul lagi; tawarkan Pengaturan.
                val intent = android.content.Intent(
                    android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                    android.net.Uri.parse("package:${context.packageName}"),
                ).addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
            }) {
                Text("Buka Pengaturan")
            }
        }
        pesan?.let {
            Spacer(Modifier.height(4.dp))
            Text(it)
        }
    }
}

