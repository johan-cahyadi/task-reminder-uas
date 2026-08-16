package com.johancahyadi.taskreminder.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface AktivitasDao {

    // Menampilkan seluruh aktivitas, diurutkan dari yang terbaru dibuat
    @Query("SELECT * FROM aktivitas ORDER BY id DESC")
    fun getAllAktivitas(): LiveData<List<Aktivitas>>

    // Menambahkan aktivitas baru
    @Insert
    suspend fun insert(aktivitas: Aktivitas)

    // Mengubah aktivitas
    @Update
    suspend fun update(aktivitas: Aktivitas)

    // Menghapus aktivitas
    @Delete
    suspend fun delete(aktivitas: Aktivitas)

    @Query("SELECT * FROM aktivitas WHERE id = :id")
    suspend fun getById(id: Int): Aktivitas?
}
