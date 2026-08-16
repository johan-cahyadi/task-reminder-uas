package com.johancahyadi.taskreminder.ui.pengaturan

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkInfo
import androidx.work.WorkManager
import com.johancahyadi.taskreminder.databinding.FragmentPengaturanBinding
import com.johancahyadi.taskreminder.util.PreferenceHelper
import com.johancahyadi.taskreminder.worker.SyncWorker

/**
 * Halaman Pengaturan (Bobot 20%) + Background Task (Bobot 15%) + Notification (Bobot 10%)
 *
 * - Nama Pengguna & Status Notifikasi disimpan via SharedPreferences (PreferenceHelper).
 * - Tombol "Mulai Background Task" menjalankan proses ±5 detik via WorkManager,
 *   menampilkan ProgressBar selama proses, lalu memicu Notification.
 */
class PengaturanFragment : Fragment() {

    private var _binding: FragmentPengaturanBinding? = null
    private val binding get() = _binding!!

    private lateinit var prefs: PreferenceHelper

    private val requestNotifPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (!granted) {
            Toast.makeText(requireContext(), "Izin notifikasi ditolak", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPengaturanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefs = PreferenceHelper(requireContext())

        // Muat nilai tersimpan (tetap ada walau app ditutup, karena SharedPreferences persisten)
        binding.editNamaPengguna.setText(prefs.namaPengguna)
        binding.switchNotifikasi.isChecked = prefs.statusNotifikasi

        binding.btnSimpanPengaturan.setOnClickListener {
            simpanPengaturan()
        }

        binding.switchNotifikasi.setOnCheckedChangeListener { _, isChecked ->
            prefs.statusNotifikasi = isChecked
            if (isChecked) mintaIzinNotifikasiJikaPerlu()
        }

        binding.btnMulaiBackgroundTask.setOnClickListener {
            jalankanBackgroundTask()
        }
    }

    private fun simpanPengaturan() {
        val nama = binding.editNamaPengguna.text.toString().trim()
        prefs.namaPengguna = if (nama.isEmpty()) "Pengguna" else nama
        prefs.statusNotifikasi = binding.switchNotifikasi.isChecked
        Toast.makeText(requireContext(), "Pengaturan disimpan", Toast.LENGTH_SHORT).show()
    }

    private fun mintaIzinNotifikasiJikaPerlu() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                requireContext(), Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            if (!granted) {
                requestNotifPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    private fun jalankanBackgroundTask() {
        mintaIzinNotifikasiJikaPerlu()

        binding.progressBackgroundTask.visibility = View.VISIBLE
        binding.btnMulaiBackgroundTask.isEnabled = false
        binding.textStatusSync.visibility = View.VISIBLE
        binding.textStatusSync.text = "Sinkronisasi sedang berjalan..."

        val request = OneTimeWorkRequestBuilder<SyncWorker>().build()
        val workManager = WorkManager.getInstance(requireContext())
        workManager.enqueue(request)

        workManager.getWorkInfoByIdLiveData(request.id).observe(viewLifecycleOwner) { info ->
            if (info != null && info.state.isFinished) {
                binding.progressBackgroundTask.visibility = View.GONE
                binding.btnMulaiBackgroundTask.isEnabled = true
                if (info.state == WorkInfo.State.SUCCEEDED) {
                    binding.textStatusSync.text = "Sinkronisasi Berhasil"
                    Toast.makeText(requireContext(), "Sinkronisasi Berhasil", Toast.LENGTH_SHORT).show()
                } else {
                    binding.textStatusSync.text = "Sinkronisasi gagal, coba lagi"
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
