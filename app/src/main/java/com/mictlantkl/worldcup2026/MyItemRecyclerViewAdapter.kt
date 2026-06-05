package com.mictlantkl.worldcup2026

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.mictlantkl.worldcup2026.data.model.TeamWrapper
import com.mictlantkl.worldcup2026.databinding.ItemTeamBinding

class TeamAdapter(
    private val onItemClick: (TeamWrapper) -> Unit
) : RecyclerView.Adapter<TeamAdapter.ViewHolder>() {

    private var items: List<TeamWrapper> = emptyList()

    fun submitList(list: List<TeamWrapper>) {
        items = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTeamBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

    inner class ViewHolder(private val binding: ItemTeamBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(teamWrapper: TeamWrapper) {
            val team = teamWrapper.team
            binding.textTeamName.text = team.name
            binding.textCountry.text = team.country ?: ""
            binding.textFounded.text = if (team.founded != null) "Fundado: ${team.founded}" else ""

            Glide.with(binding.imageFlag)
                .load(team.logo)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.imageFlag)

            // Manejar clic en el elemento
            binding.root.setOnClickListener {
                onItemClick(teamWrapper)
            }
        }
    }
}