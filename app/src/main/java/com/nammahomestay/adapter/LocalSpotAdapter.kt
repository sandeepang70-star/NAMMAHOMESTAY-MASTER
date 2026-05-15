package com.nammahomestay.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammahomestay.databinding.ItemLocalSpotBinding
import com.nammahomestay.model.LocalSpot

class LocalSpotAdapter(
    private val onDelete: (LocalSpot) -> Unit
) : ListAdapter<LocalSpot, LocalSpotAdapter.SpotVH>(DiffCallback()) {

    inner class SpotVH(val binding: ItemLocalSpotBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        SpotVH(ItemLocalSpotBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: SpotVH, position: Int) {
        val spot = getItem(position)
        holder.binding.apply {
            tvSpotName.text = spot.name
            tvSpotDesc.text = spot.description
            tvDistance.text = "${spot.distanceKm} km away"
            tvSpotType.text = getTypeEmoji(spot.type) + " " + spot.type
            btnDeleteSpot.setOnClickListener { onDelete(spot) }
        }
    }

    private fun getTypeEmoji(type: String) = when (type.lowercase()) {
        "waterfall" -> "💧"
        "viewpoint" -> "🏔️"
        "temple" -> "🛕"
        "farm" -> "🌾"
        "beach" -> "🏖️"
        else -> "📍"
    }

    class DiffCallback : DiffUtil.ItemCallback<LocalSpot>() {
        override fun areItemsTheSame(a: LocalSpot, b: LocalSpot) = a.id == b.id
        override fun areContentsTheSame(a: LocalSpot, b: LocalSpot) = a == b
    }
}