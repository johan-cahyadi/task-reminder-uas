package com.johancahyadi.taskreminder.ui.aktivitas

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.johancahyadi.taskreminder.data.Aktivitas
import com.johancahyadi.taskreminder.databinding.FragmentDataAktivitasBinding
import com.johancahyadi.taskreminder.viewmodel.AktivitasViewModel

/**
 * Halaman Data Aktivitas (Bobot 35%)
 * Menampilkan seluruh aktivitas, tambah, ubah, hapus - semua via Room Database.
 */
class DataAktivitasFragment : Fragment() {

    private var _binding: FragmentDataAktivitasBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AktivitasViewModel by viewModels()
    private lateinit var adapter: AktivitasAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDataAktivitasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = AktivitasAdapter(
            onItemClick = { aktivitas -> bukaEdit(aktivitas) }
        )
        binding.recyclerViewAktivitas.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewAktivitas.adapter = adapter

        viewModel.semuaAktivitas.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
            binding.textEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.fabTambah.setOnClickListener {
            startActivity(Intent(requireContext(), TambahEditAktivitasActivity::class.java))
        }
    }

    private fun bukaEdit(aktivitas: Aktivitas) {
        val intent = Intent(requireContext(), TambahEditAktivitasActivity::class.java)
        intent.putExtra(TambahEditAktivitasActivity.EXTRA_ID, aktivitas.id)
        intent.putExtra(TambahEditAktivitasActivity.EXTRA_JUDUL, aktivitas.judul)
        intent.putExtra(TambahEditAktivitasActivity.EXTRA_DESKRIPSI, aktivitas.deskripsi)
        intent.putExtra(TambahEditAktivitasActivity.EXTRA_TANGGAL, aktivitas.tanggal)
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
