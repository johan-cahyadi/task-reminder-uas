package com.johancahyadi.taskreminder.ui.aktivitas

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.johancahyadi.taskreminder.data.Aktivitas
import com.johancahyadi.taskreminder.databinding.ItemAktivitasBinding

class AktivitasAdapter(
    private val onItemClick: (Aktivitas) -> Unit
) : ListAdapter<Aktivitas, AktivitasAdapter.ViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAktivitasBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemAktivitasBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(aktivitas: Aktivitas) {
            binding.textJudul.text = aktivitas.judul
            binding.textDeskripsi.text = aktivitas.deskripsi
            binding.textTanggal.text = aktivitas.tanggal
            binding.root.setOnClickListener { onItemClick(aktivitas) }
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Aktivitas>() {
            override fun areItemsTheSame(oldItem: Aktivitas, newItem: Aktivitas) =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: Aktivitas, newItem: Aktivitas) =
                oldItem == newItem
        }
    }
}
