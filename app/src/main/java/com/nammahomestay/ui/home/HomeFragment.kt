package com.nammahomestay.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammahomestay.R
import com.nammahomestay.adapter.PhotoAdapter
import com.nammahomestay.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.loadHomeStay()

        viewModel.loading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.homeStay.observe(viewLifecycleOwner) { stay ->
            if (stay != null) populateUI(stay) else showEmptyState()
        }

        binding.fabEditProfile.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_editProfile)
        }
    }

    private fun populateUI(stay: com.nammahomestay.model.HomeStay) {
        binding.tvPropertyName.text = stay.propertyName.ifEmpty { "My HomeStay" }
        binding.tvHostName.text = "Host: ${stay.hostName}"
        binding.tvLocation.text = "📍 ${stay.location}"
        binding.tvDailyRate.text = "₹${stay.dailyRate} / night"
        binding.tvDescription.text = stay.description.ifEmpty { "No description added yet." }

        binding.checkClean.isChecked = stay.isClean
        binding.checkWater.isChecked = stay.hasSafeWater
        binding.checkToilet.isChecked = stay.hasToilet
        binding.checkWifi.isChecked = stay.hasWifi
        binding.checkFamily.isChecked = stay.isFamilyFriendly

        binding.tvVerifiedBadge.visibility =
            if (stay.isVerified) View.VISIBLE else View.GONE

        if (stay.photoUrls.isNotEmpty()) {
            binding.cardPhotos.visibility = View.VISIBLE
            val adapter = PhotoAdapter(stay.photoUrls)
            binding.viewPagerPhotos.adapter = adapter
            // DotsIndicator v5.0 uses attachTo()
            binding.dotsIndicator.attachTo(binding.viewPagerPhotos)
        } else {
            binding.cardPhotos.visibility = View.GONE
        }
    }

    private fun showEmptyState() {
        binding.tvPropertyName.text = "Set Up Your HomeStay"
        binding.tvHostName.text = "Tap the ✏️ button to begin"
        binding.cardPhotos.visibility = View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}