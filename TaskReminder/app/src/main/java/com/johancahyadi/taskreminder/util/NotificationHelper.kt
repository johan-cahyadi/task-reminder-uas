package com.johancahyadi.taskreminder.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import android.Manifest
import android.content.pm.PackageManager
import com.johancahyadi.taskreminder.R

object NotificationHelper {

    private const val CHANNEL_ID = "task_reminder_channel"
    private const val CHANNEL_NAME = "Sinkronisasi Data"
    private const val NOTIF_ID = 1001

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Notifikasi hasil sinkronisasi data aktivitas"
            }
            val manager = context.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    /**
     * Menampilkan notifikasi "Sinkronisasi Berhasil" setelah Background Task selesai.
     * Hanya dikirim jika status notifikasi di Pengaturan diaktifkan (ON).
     */
    fun kirimNotifikasiSinkronisasiBerhasil(context: Context) {
        val prefs = PreferenceHelper(context)
        if (!prefs.statusNotifikasi) return // Jika notifikasi OFF, tidak dikirim

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Sinkronisasi Berhasil")
            .setContentText("Semua aktivitas berhasil diperbarui.")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)

        if (ContextCompat.checkSelfPermission(
                context, Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED || Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU
        ) {
            NotificationManagerCompat.from(context).notify(NOTIF_ID, builder.build())
        }
    }
}
