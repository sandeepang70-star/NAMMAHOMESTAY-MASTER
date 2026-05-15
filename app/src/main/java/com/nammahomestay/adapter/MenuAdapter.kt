package com.nammahomestay.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammahomestay.databinding.ItemMenuBinding
import com.nammahomestay.model.MenuItem

class MenuAdapter(
    private val onToggle: (MenuItem) -> Unit,
    private val onDelete: (MenuItem) -> Unit
) : ListAdapter<MenuItem, MenuAdapter.MenuVH>(DiffCallback()) {

    inner class MenuVH(val binding: ItemMenuBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        MenuVH(ItemMenuBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: MenuVH, position: Int) {
        val item = getItem(position)
        holder.binding.apply {
            tvDishName.text = item.name
            tvDishDesc.text = item.description
            tvVegBadge.text = if (item.isVeg) "🌿 Veg" else "🍖 Non-Veg"
            switchAvailable.isChecked = item.isAvailableToday
            switchAvailable.setOnCheckedChangeListener { _, _ -> onToggle(item) }
            btnDelete.setOnClickListener { onDelete(item) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<MenuItem>() {
        override fun areItemsTheSame(a: MenuItem, b: MenuItem) = a.id == b.id
        override fun areContentsTheSame(a: MenuItem, b: MenuItem) = a == b
    }
}