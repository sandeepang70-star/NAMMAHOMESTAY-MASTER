package com.nammahomestay.ui.inquiry

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammahomestay.adapter.InquiryAdapter
import com.nammahomestay.databinding.FragmentInquiryBinding

class InquiryFragment : Fragment() {

    private var _binding: FragmentInquiryBinding? = null
    private val binding get() = _binding!!
    private val viewModel: InquiryViewModel by viewModels()
    private lateinit var adapter: InquiryAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInquiryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = InquiryAdapter(
            onCall = { inquiry ->
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${inquiry.phone}"))
                startActivity(intent)
                viewModel.markRead(inquiry.id)
            },
            onRead = { viewModel.markRead(it.id) }
        )

        binding.rvInquiries.layoutManager = LinearLayoutManager(requireContext())
        binding.rvInquiries.adapter = adapter

        viewModel.loadInquiries()

        viewModel.loading.observe(viewLifecycleOwner) {
            binding.progressBar.visibility = if (it) View.VISIBLE else View.GONE
        }

        viewModel.inquiries.observe(viewLifecycleOwner) {
            adapter.submitList(it)
            binding.tvEmptyInquiry.visibility = if (it.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}