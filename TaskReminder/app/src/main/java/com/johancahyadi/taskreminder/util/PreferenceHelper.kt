package com.johancahyadi.taskreminder.util

import android.content.Context
import android.content.SharedPreferences

/**
 * Wrapper untuk SharedPreferences.
 * Menyimpan pengaturan aplikasi: Nama Pengguna & Status Notifikasi (ON/OFF).
 * Data ini tetap tersimpan walaupun aplikasi ditutup karena disimpan
 * secara persisten oleh sistem Android (bukan di memori).
 */
class PreferenceHelper(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    var namaPengguna: String
        get() = prefs.getString(KEY_NAMA, "Pengguna") ?: "Pengguna"
        set(value) = prefs.edit().putString(KEY_NAMA, value).apply()

    var statusNotifikasi: Boolean
        get() = prefs.getBoolean(KEY_NOTIF, true)
        set(value) = prefs.edit().putBoolean(KEY_NOTIF, value).apply()

    companion object {
        private const val PREF_NAME = "task_reminder_prefs"
        private const val KEY_NAMA = "nama_pengguna"
        private const val KEY_NOTIF = "status_notifikasi"
    }
}
