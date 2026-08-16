package com.johancahyadi.taskreminder.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.johancahyadi.taskreminder.data.AppDatabase
import com.johancahyadi.taskreminder.data.Aktivitas
import kotlinx.coroutines.launch

class AktivitasViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).aktivitasDao()

    val semuaAktivitas: LiveData<List<Aktivitas>> = dao.getAllAktivitas()

    fun tambah(aktivitas: Aktivitas) = viewModelScope.launch {
        dao.insert(aktivitas)
    }

    fun ubah(aktivitas: Aktivitas) = viewModelScope.launch {
        dao.update(aktivitas)
    }

    fun hapus(aktivitas: Aktivitas) = viewModelScope.launch {
        dao.delete(aktivitas)
    }
}
