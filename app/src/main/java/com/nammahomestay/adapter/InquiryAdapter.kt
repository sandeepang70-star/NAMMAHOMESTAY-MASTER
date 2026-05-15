package com.nammahomestay.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammahomestay.databinding.ItemInquiryBinding
import com.nammahomestay.model.Inquiry
import java.text.SimpleDateFormat
import java.util.*

class InquiryAdapter(
    private val onCall: (Inquiry) -> Unit,
    private val onRead: (Inquiry) -> Unit
) : ListAdapter<Inquiry, InquiryAdapter.InquiryVH>(DiffCallback()) {

    inner class InquiryVH(val binding: ItemInquiryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        InquiryVH(ItemInquiryBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: InquiryVH, position: Int) {
        val inquiry = getItem(position)
        holder.binding.apply {
            tvTravelerName.text = inquiry.travelerName
            tvMessage.text = inquiry.message
            tvTime.text = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
                .format(Date(inquiry.timestamp))
            viewUnread.visibility = if (!inquiry.isRead) android.view.View.VISIBLE else android.view.View.GONE
            btnCall.setOnClickListener { onCall(inquiry) }
            root.setOnClickListener { onRead(inquiry) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Inquiry>() {
        override fun areItemsTheSame(a: Inquiry, b: Inquiry) = a.id == b.id
        override fun areContentsTheSame(a: Inquiry, b: Inquiry) = a == b
    }
}