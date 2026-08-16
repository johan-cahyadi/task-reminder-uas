package com.johancahyadi.taskreminder.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.johancahyadi.taskreminder.util.NotificationHelper
import kotlinx.coroutines.delay

/**
 * Background Task menggunakan WorkManager.
 * Mensimulasikan proses sinkronisasi data selama ±5 detik,
 * lalu mengirim Notification "Sinkronisasi Berhasil".
 */
class SyncWorker(context: Context, params: WorkerParameters) :
    CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        // Simulasi proses sinkronisasi data selama 5 detik
        delay(5000)

        // Kirim notifikasi setelah proses selesai
        NotificationHelper.kirimNotifikasiSinkronisasiBerhasil(applicationContext)

        return Result.success()
    }
}
