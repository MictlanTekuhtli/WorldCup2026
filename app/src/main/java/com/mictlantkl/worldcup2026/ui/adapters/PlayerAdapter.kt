package com.mictlantkl.worldcup2026.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.mictlantkl.worldcup2026.data.model.Player
import com.mictlantkl.worldcup2026.databinding.ItemPlayerBinding

class PlayerAdapter : RecyclerView.Adapter<PlayerAdapter.ViewHolder>() {

    private var players: List<Player> = emptyList()

    fun submitList(list: List<Player>) {
        players = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPlayerBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(players[position])
    }

    override fun getItemCount() = players.size

    inner class ViewHolder(private val binding: ItemPlayerBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(player: Player) {
            binding.textPlayerName.text = player.name
            binding.textPosition.text = player.position ?: ""
            binding.textNumber.text = player.number?.let { "#$it" } ?: ""
            binding.textAge.text = player.age?.let { "$it años" } ?: ""

            Glide.with(binding.imagePlayer)
                .load(player.photo)
                .placeholder(android.R.drawable.ic_menu_camera)
                .circleCrop()
                .into(binding.imagePlayer)
        }
    }
}