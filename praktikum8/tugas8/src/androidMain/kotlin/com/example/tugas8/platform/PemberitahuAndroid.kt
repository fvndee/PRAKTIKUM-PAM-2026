package com.example.tugas8.platform

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class PemberitahuAndroid(private val context: Context) : Pemberitahu {

    override fun tampilkan(judul: String, isi: String) {
        Log.i("P8_NOTIF", "$judul: $isi")

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val kanal = NotificationChannel(
            "status",
            "Status laporan",
            NotificationManager.IMPORTANCE_DEFAULT,
        )
        manager.createNotificationChannel(kanal)

        val notif = NotificationCompat.Builder(context, "status")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(judul)
            .setContentText(isi)
            .build()

        // Tanpa izin POST_NOTIFICATIONS, notify() dilewati sistem; aplikasi tetap jalan.
        runCatching {
            NotificationManagerCompat.from(context).notify(1, notif)
        }
    }
}
