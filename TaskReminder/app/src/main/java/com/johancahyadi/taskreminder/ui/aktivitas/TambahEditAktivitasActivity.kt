package com.johancahyadi.taskreminder.ui.aktivitas

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.johancahyadi.taskreminder.data.Aktivitas
import com.johancahyadi.taskreminder.databinding.ActivityTambahEditAktivitasBinding
import com.johancahyadi.taskreminder.viewmodel.AktivitasViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

/**
 * Satu halaman dipakai untuk 2 fungsi sekaligus (efisien & sesuai contoh output soal):
 * - Tambah Aktivitas (EXTRA_ID tidak dikirim)
 * - Ubah / Hapus Aktivitas (EXTRA_ID dikirim dari item yang di-klik)
 */
class TambahEditAktivitasActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTambahEditAktivitasBinding
    private val viewModel: AktivitasViewModel by lazy {
        androidx.lifecycle.ViewModelProvider(this)[AktivitasViewModel::class.java]
    }

    private var idAktivitas: Int = -1
    private var tanggalTerpilih: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTambahEditAktivitasBinding.inflate(layoutInflater)
        setContentView(binding.root)

        idAktivitas = intent.getIntExtra(EXTRA_ID, -1)
        val modeEdit = idAktivitas != -1

        if (modeEdit) {
            binding.toolbarTitle.text = "Edit Aktivitas"
            binding.editJudul.setText(intent.getStringExtra(EXTRA_JUDUL))
            binding.editDeskripsi.setText(intent.getStringExtra(EXTRA_DESKRIPSI))
            tanggalTerpilih = intent.getStringExtra(EXTRA_TANGGAL) ?: ""
            binding.editTanggal.setText(tanggalTerpilih)
            binding.btnHapus.visibility = android.view.View.VISIBLE
        } else {
            binding.toolbarTitle.text = "Tambah Aktivitas"
            binding.btnHapus.visibility = android.view.View.GONE
        }

        binding.editTanggal.setOnClickListener { tampilkanDatePicker() }

        binding.btnSimpan.setOnClickListener { simpanAktivitas(modeEdit) }

        binding.btnHapus.setOnClickListener {
            viewModel.hapus(
                Aktivitas(
                    id = idAktivitas,
                    judul = binding.editJudul.text.toString(),
                    deskripsi = binding.editDeskripsi.text.toString(),
                    tanggal = tanggalTerpilih
                )
            )
            Toast.makeText(this, "Aktivitas dihapus", Toast.LENGTH_SHORT).show()
            finish()
        }

        binding.btnBack.setOnClickListener { finish() }
    }

    private fun tampilkanDatePicker() {
        val kalender = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, year, month, day ->
                val format = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID"))
                kalender.set(year, month, day)
                tanggalTerpilih = format.format(kalender.time)
                binding.editTanggal.setText(tanggalTerpilih)
            },
            kalender.get(Calendar.YEAR),
            kalender.get(Calendar.MONTH),
            kalender.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun simpanAktivitas(modeEdit: Boolean) {
        val judul = binding.editJudul.text.toString().trim()
        val deskripsi = binding.editDeskripsi.text.toString().trim()

        if (judul.isEmpty() || deskripsi.isEmpty() || tanggalTerpilih.isEmpty()) {
            Toast.makeText(this, "Semua field wajib diisi", Toast.LENGTH_SHORT).show()
            return
        }

        if (modeEdit) {
            viewModel.ubah(Aktivitas(idAktivitas, judul, deskripsi, tanggalTerpilih))
            Toast.makeText(this, "Aktivitas diperbarui", Toast.LENGTH_SHORT).show()
        } else {
            viewModel.tambah(Aktivitas(judul = judul, deskripsi = deskripsi, tanggal = tanggalTerpilih))
            Toast.makeText(this, "Aktivitas ditambahkan", Toast.LENGTH_SHORT).show()
        }
        finish()
    }

    companion object {
        const val EXTRA_ID = "extra_id"
        const val EXTRA_JUDUL = "extra_judul"
        const val EXTRA_DESKRIPSI = "extra_deskripsi"
        const val EXTRA_TANGGAL = "extra_tanggal"
    }
}
