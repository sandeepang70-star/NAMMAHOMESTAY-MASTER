package com.nammahomestay.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.nammahomestay.databinding.ItemPhotoBinding

class PhotoAdapter(private val urls: List<String>) :
    RecyclerView.Adapter<PhotoAdapter.PhotoVH>() {

    inner class PhotoVH(val binding: ItemPhotoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        PhotoVH(ItemPhotoBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: PhotoVH, position: Int) {
        Glide.with(holder.binding.root).load(urls[position])
            .centerCrop().into(holder.binding.ivPhoto)
    }

    override fun getItemCount() = urls.size
}