package com.johancahyadi.taskreminder.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity Room Database untuk satu data Aktivitas.
 * Sesuai ketentuan soal, setiap data minimal terdiri dari:
 * Judul Aktivitas, Deskripsi, Tanggal.
 */
@Entity(tableName = "aktivitas")
data class Aktivitas(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val judul: String,
    val deskripsi: String,
    val tanggal: String
)
