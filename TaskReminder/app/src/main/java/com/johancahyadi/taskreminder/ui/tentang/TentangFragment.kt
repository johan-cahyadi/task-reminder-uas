package com.johancahyadi.taskreminder.ui.tentang

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.johancahyadi.taskreminder.databinding.FragmentTentangBinding

/**
 * Halaman Tentang (bagian dari Dashboard).
 * Menampilkan informasi singkat aplikasi & identitas pembuat.
 */
class TentangFragment : Fragment() {

    private var _binding: FragmentTentangBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTentangBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.textTentangIsi.text =
            "Task Reminder v1.0\n\n" +
            "Aplikasi pencatat aktivitas harian dengan pengingat notifikasi.\n" +
            "Dibuat untuk memenuhi Ujian Akhir Semester mata kuliah Pemrograman Bergerak (IF701).\n\n" +
            "Nama  : Johan Cahyadi\n" +
            "NIM   : 230401010155\n" +
            "Prodi : PJJ Informatika - Universitas Siber Asia"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
